package io.github.vitorhgomesl.tomichi.domain.exception;

import io.github.vitorhgomesl.tomichi.domain.TaskId;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(TaskId id) {
        super("Task with id " +  " not found");
    }
}
