package com.matiasbarraza.tasksapp.factory;

import com.matiasbarraza.tasksapp.domain.entities.TaskList;

import java.util.List;

public final class TaskListFactory {

    private TaskListFactory() {
    }

    public static TaskList personal() {

        return new TaskList(
                1L,
                "Personal",
                "Personal tasks",
                null,
                TestClock.NOW,
                TestClock.NOW);
    }

    public static TaskList work() {

        return new TaskList(
                2L,
                "Work",
                "Work related tasks",
                null,
                TestClock.NOW,
                TestClock.NOW);
    }

    public static TaskList study() {

        return new TaskList(
                3L,
                "Study",
                "Learning and courses",
                null,
                TestClock.NOW,
                TestClock.NOW);
    }

    public static List<TaskList> all() {

        return List.of(
                personal(),
                work(),
                study());
    }


    public static TaskList withoutId() {
        return new TaskList(
                null,
                "Personal",
                "Personal tasks",
                null,
                TestClock.NOW,
                TestClock.NOW);
    }

}