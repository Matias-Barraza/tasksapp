package com.matiasbarraza.tasksapp.config;

import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.domain.enums.TaskPriority;
import com.matiasbarraza.tasksapp.domain.enums.TaskStatus;
import com.matiasbarraza.tasksapp.repositories.TaskListRepository;
import com.matiasbarraza.tasksapp.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final TaskListRepository taskListRepository;
    private final TaskRepository taskRepository;
    private final Clock clock;

    @Override
    public void run(String... args) {

        if (taskListRepository.count() > 0) {
            log.warn("The database already contains data. Initial load skipped.");
            return;
        }

        log.info("Loading test data...");

        LocalDateTime now = LocalDateTime.now(clock);

        // TASK LISTS
        TaskList personal = new TaskList(null, "Personal", "Personal tasks", null, now, now);
        TaskList work = new TaskList(null, "Work", "Work related tasks", null, now, now);
        TaskList study = new TaskList(null, "Study", "Learning and courses", null, now, now);
        TaskList shopping = new TaskList(null, "Shopping", "Things to buy", null, now, now);

        taskListRepository.saveAll(List.of(personal, work, study, shopping));

        // TASKS
        List<Task> tasks = List.of(

                new Task(
                        null,
                        "Go to the gym",
                        "Workout session for 1 hour",
                        now.plusDays(1),
                        TaskStatus.OPEN,
                        TaskPriority.MEDIUM,
                        personal,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Call mom",
                        "Weekly call",
                        now.plusDays(2),
                        TaskStatus.OPEN,
                        TaskPriority.LOW,
                        personal,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Finish backend API",
                        "Complete REST endpoints",
                        now.plusDays(3),
                        TaskStatus.OPEN,
                        TaskPriority.HIGH,
                        work,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Team meeting",
                        "Sprint planning meeting",
                        now.plusDays(1),
                        TaskStatus.OPEN,
                        TaskPriority.MEDIUM,
                        work,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Study Spring Security",
                        "Learn JWT authentication",
                        now.plusDays(5),
                        TaskStatus.OPEN,
                        TaskPriority.HIGH,
                        study,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Read Clean Code",
                        "Read chapter 3 and 4",
                        now.plusDays(7),
                        TaskStatus.OPEN,
                        TaskPriority.MEDIUM,
                        study,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Buy groceries",
                        "Milk, eggs, bread",
                        now.plusDays(1),
                        TaskStatus.OPEN,
                        TaskPriority.LOW,
                        shopping,
                        now,
                        now
                ),

                new Task(
                        null,
                        "Buy a new keyboard",
                        "Mechanical keyboard",
                        now.plusDays(10),
                        TaskStatus.OPEN,
                        TaskPriority.LOW,
                        shopping,
                        now,
                        now
                )
        );

        taskRepository.saveAll(tasks);

        log.info("Test data loaded successfully. TaskLists: {}, Tasks: {}",
                taskListRepository.count(),
                taskRepository.count());
    }
}