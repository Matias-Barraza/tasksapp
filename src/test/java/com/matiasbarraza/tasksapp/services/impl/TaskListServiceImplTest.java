package com.matiasbarraza.tasksapp.services.impl;

import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.factory.TaskListFactory;
import com.matiasbarraza.tasksapp.factory.TestClock;
import com.matiasbarraza.tasksapp.repositories.TaskListRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskListServiceImplTest {

    @Mock
    private TaskListRepository repository;

    private TaskListServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TaskListServiceImpl(
                repository,
                TestClock.CLOCK
        );
    }

    @Test
    void shouldFindAllTaskLists() {
        // Given
        when(repository.findAll())
                .thenReturn(TaskListFactory.all());

        // When
        List<TaskList> result = service.findAll();

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(3, result.size());
        assertEquals("Personal", result.getFirst().getTitle());
        assertEquals("Personal tasks", result.getFirst().getDescription());
        verify(repository).findAll();
    }

    @Test
    void shouldFindTaskListById() {
        // Given
        TaskList taskList = TaskListFactory.personal();
        when(repository.findById(anyLong())).thenReturn(Optional.of(taskList));

        // When
        Optional<TaskList> result = service.findById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Personal", result.get().getTitle());
        verify(repository).findById(1L);

    }

    @Test
    void shouldReturnEmptyWhenTaskListNotFound() {
        // Given
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Whhen
        Optional<TaskList> result = service.findById(99L);

        //Then
        assertTrue(result.isEmpty());
        verify(repository).findById(99L);

    }

    @Test
    void shouldCreateTaskList() {
        // Given
        TaskList input = TaskListFactory.withoutId();
        TaskList saved = TaskListFactory.personal();
        when(repository.save(any(TaskList.class))).thenReturn(saved);

        // When
        TaskList result = service.create(input);

        // Then
        assertNotNull(result);
        assertSame(saved, result);

        ArgumentCaptor<TaskList> captor = ArgumentCaptor.forClass(TaskList.class);

        verify(repository, times(1)).save(captor.capture());

        TaskList taskListSaved = captor.getValue();

        assertAll(
                () -> assertNull(taskListSaved.getId()),
                () -> assertEquals("Personal", taskListSaved.getTitle()),
                () -> assertEquals("Personal tasks", taskListSaved.getDescription()),
                () -> assertEquals(TestClock.NOW, taskListSaved.getCreatedAt()),
                () -> assertEquals(TestClock.NOW, taskListSaved.getUpdatedAt())
        );
    }

    @Test
    void shouldUpdateTaskList() {
        // Given
        TaskList existing = TaskListFactory.personal();
        TaskList input = new TaskList(1L, "Updated title", "Updated description",
                null, existing.getCreatedAt(), existing.getUpdatedAt()
        );
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(TaskList.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        TaskList result = service.update(1L, input);

        // Then
        assertNotNull(result);
        assertEquals("Updated title", result.getTitle());
        assertEquals("Updated description", result.getDescription());

        ArgumentCaptor<TaskList> captor = ArgumentCaptor.forClass(TaskList.class);
        verify(repository).save(captor.capture());
        TaskList saved = captor.getValue();
        assertAll(
                () -> assertEquals(1L, saved.getId()),
                () -> assertEquals("Updated title", saved.getTitle()),
                () -> assertEquals("Updated description", saved.getDescription()),
                () -> assertEquals(existing.getCreatedAt(), saved.getCreatedAt()),
                () -> assertEquals(TestClock.NOW, saved.getUpdatedAt())
        );
    }

    @Test
    void shouldThrowExceptionWhenIdIsNull() {
        // Given
        Long id = 1L;
        TaskList input = TaskListFactory.withoutId();

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> {service.update(id, input);});

        assertEquals("Task List must have an ID", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenIdsDoNotMatch() {
        // Given
        Long id = 1L;
        TaskList input = new TaskList(2L, "Different ID", "Description", null, null, null);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> {service.update(id, input);});

        assertEquals("Attempting to change task list ID, this is not permitted", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenTaskListNotFound() {
        // Given
        Long id = 1L;
        TaskList input = new TaskList(1L, "Valid ID", "But scales to empty", null, null, null);
        when(repository.findById(id)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.update(id, input);
        });

        assertEquals("Task List not found", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldDeleteTaskList() {
        // Given
        Long id = 1L;

        // When
        service.delete(id);

        // Then
        verify(repository).deleteById(id);
    }

}
