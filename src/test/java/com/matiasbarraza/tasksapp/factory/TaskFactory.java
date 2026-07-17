package com.matiasbarraza.tasksapp.factory;

import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.domain.enums.TaskPriority;
import com.matiasbarraza.tasksapp.domain.enums.TaskStatus;

public final class TaskFactory {

    private TaskFactory() {
    }

    public static Task personal() {
        return new Task(
                1L,
                "Go to the gym",
                "Workout session",
                TestClock.NOW.plusDays(1),
                TaskStatus.OPEN,
                TaskPriority.MEDIUM,
                TaskListFactory.personal(),
                TestClock.NOW,
                TestClock.NOW
        );
    }

    public static Task work() {
        return new Task(
                2L,
                "Finish backend API",
                "Complete REST endpoints",
                TestClock.NOW.plusDays(2),
                TaskStatus.OPEN,
                TaskPriority.HIGH,
                TaskListFactory.work(),
                TestClock.NOW,
                TestClock.NOW
        );
    }

    public static Task study() {
        return new Task(
                null,
                "Study Spring Security",
                "Learn JWT authentication",
                TestClock.NOW.plusDays(5),
                TaskStatus.OPEN,
                TaskPriority.HIGH,
                TaskListFactory.study(),
                TestClock.NOW,
                TestClock.NOW
        );
    }



    public static Task withoutTitle() {
        return new Task(
                null,
                "",
                "",
                null,
                TaskStatus.OPEN,
                TaskPriority.MEDIUM,
                TaskListFactory.personal(),
                TestClock.NOW,
                TestClock.NOW
        );
    }

}