package com.matiasbarraza.tasksapp.repositories;

import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, Long> {

}
