package com.matiasbarraza.tasksapp.services.impl;

import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.domain.enums.*;
import com.matiasbarraza.tasksapp.factory.*;
import com.matiasbarraza.tasksapp.repositories.TaskListRepository;
import com.matiasbarraza.tasksapp.repositories.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskListRepository taskListRepository;

    private TaskServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TaskServiceImpl(
                taskListRepository,
                taskRepository,
                TestClock.CLOCK
        );
    }

    @Test
    void shouldFindAllTasks() {
        // Given
        when(taskRepository.findByTaskListId(1L)).thenReturn(
                List.of(TaskFactory.personal(), TaskFactory.work()));

        // When
        List<Task> result = service.findAll(1L);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(taskRepository).findByTaskListId(1L);
    }

    @Test
    void shouldFindTaskById() {
        // Given
        Task task = TaskFactory.personal();

        when(taskRepository.findByTaskListIdAndId(1L, 1L))
                .thenReturn(Optional.of(task));

        // When
        Optional<Task> result = service.findById(1L, 1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Go to the gym", result.get().getTitle());

        verify(taskRepository).findByTaskListIdAndId(1L, 1L);
    }

    @Test
    void shouldReturnEmptyWhenTaskNotFound() {
        // Given
        when(taskRepository.findByTaskListIdAndId(1L, 99L))
                .thenReturn(Optional.empty());

        // When
        Optional<Task> result = service.findById(1L, 99L);

        // Then
        assertTrue(result.isEmpty());

        verify(taskRepository).findByTaskListIdAndId(1L, 99L);
    }

    @Test
    void shouldCreateTask() {
        // Given
        Task input = TaskFactory.study();
        TaskList taskList = TaskListFactory.personal();

        when(taskListRepository.findById(1L))
                .thenReturn(Optional.of(taskList));

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Task result = service.create(1L, input);

        // Then
        assertNotNull(result);

        ArgumentCaptor<Task> captor =
                ArgumentCaptor.forClass(Task.class);

        verify(taskRepository).save(captor.capture());

        Task saved = captor.getValue();

        assertAll(
                () -> assertNull(saved.getId()),
                () -> assertEquals("Study Spring Security", saved.getTitle()),
                () -> assertEquals(TaskStatus.OPEN, saved.getStatus()),
                () -> assertEquals(TaskPriority.HIGH, saved.getPriority()),
                () -> assertEquals(TestClock.NOW, saved.getCreatedAt()),
                () -> assertEquals(TestClock.NOW, saved.getUpdatedAt())
        );
    }

    @Test
    void shouldUseMediumPriorityWhenPriorityIsNull() {
        // Given
        Task task = TaskFactory.study();
        task.setPriority(null);

        TaskList taskList = TaskListFactory.personal();

        when(taskListRepository.findById(1L))
                .thenReturn(Optional.of(taskList));

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        service.create(1L, task);

        // Then
        ArgumentCaptor<Task> captor =
                ArgumentCaptor.forClass(Task.class);

        verify(taskRepository).save(captor.capture());

        assertEquals(
                TaskPriority.MEDIUM,
                captor.getValue().getPriority()
        );
    }

    @Test
    void shouldThrowExceptionWhenTaskHasIdOnCreate() {
        // Given
        Task task = TaskFactory.personal();

        // When & Then
        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.create(1L, task)
                );

        assertEquals(
                "Task cannot have an ID",
                exception.getMessage()
        );

        verify(taskRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenTaskTitleIsBlank() {
        // Given
        Task task = TaskFactory.withoutTitle();

        // When & Then
        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.create(1L, task)
                );

        assertEquals(
                "Task must have a title",
                exception.getMessage()
        );

        verify(taskRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenTaskListDoesNotExist() {
        // Given
        when(taskListRepository.findById(1L))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(
                IllegalArgumentException.class,
                () -> service.create(1L, TaskFactory.study())
        );

        verify(taskRepository, never()).save(any());
    }

    @Test
    void shouldUpdateTask() {
        // Given
        Task existing = TaskFactory.personal();

        Task input = new Task(
                1L,
                "Updated task",
                "Updated description",
                TestClock.NOW.plusDays(3),
                TaskStatus.OPEN,
                TaskPriority.HIGH,
                existing.getTaskList(),
                existing.getCreatedAt(),
                existing.getUpdatedAt()
        );

        when(taskRepository.findByTaskListIdAndId(1L, 1L))
                .thenReturn(Optional.of(existing));

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Task result = service.update(1L, 1L, input);

        // Then
        assertEquals("Updated task", result.getTitle());
        assertEquals(TaskStatus.OPEN, result.getStatus());

        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void shouldThrowExceptionWhenTaskIdIsNull() {
        Task task = TaskFactory.study();

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.update(1L, 1L, task)
                );

        assertEquals(
                "Task must have an ID",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionWhenTaskIdsDoNotMatch() {
        Task task = TaskFactory.personal();
        task.setId(2L);

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.update(1L, 1L, task)
                );

        assertEquals(
                "Task IDs do not match",
                exception.getMessage()
        );
    }

    @Test
    void shouldDeleteTask() {
        // When
        service.delete(1L, 1L);

        // Then
        verify(taskRepository)
                .deleteByTaskListIdAndId(1L, 1L);
    }
}