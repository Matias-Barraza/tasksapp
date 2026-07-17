package com.matiasbarraza.tasksapp.repositories;

import com.matiasbarraza.tasksapp.domain.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTaskListId(Long taskListId);

    Optional<Task> findByTaskListIdAndId(Long taskListId, Long taskId);

    void deleteByTaskListIdAndId(Long taskListId, Long taskId);

}