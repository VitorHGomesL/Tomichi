package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import io.github.vitorhgomesl.tomichi.domain.TaskId;

import java.time.LocalDateTime;
import java.util.Objects;

public class TaskRecordModel {
    private TaskId recordId;
    private final TaskModel task;
    private TaskStatus taskStatus;
    private LocalDateTime recordScheduledDate;
    private final LocalDateTime recordCreatedAt;
    private LocalDateTime recordUpdatedAt;
    private LocalDateTime recordCompletedAt;

    public TaskRecordModel(TaskModel task) {
        this.task = task;
        this.taskStatus = TaskStatus.PENDING;
        this.recordCreatedAt = LocalDateTime.now();
    }

    //=======GETTERS=======

    public TaskId getRecordId() {
        return recordId;
    }

    public TaskModel getTask() {
        return task;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public LocalDateTime getRecordScheduledDate() {
        return recordScheduledDate;
    }

    public LocalDateTime getRecordCreatedAt() {
        return recordCreatedAt;
    }

    public LocalDateTime getRecordUpdatedAt() {
        return recordUpdatedAt;
    }

    public LocalDateTime getRecordCompletedAt() {
        return recordCompletedAt;
    }

    //=======SETTERS=======

    public void setTaskStatus(TaskStatus taskStatus) {

        Objects.requireNonNull(taskStatus, "Task status cannot be null.");

        if(taskStatus == this.taskStatus) {
            throw new IllegalStateException("Task already has this status.");
        }

        this.taskStatus = taskStatus;

        if(taskStatus == TaskStatus.DONE){
            this.recordCompletedAt = LocalDateTime.now();
        }
        else if(taskStatus == TaskStatus.PENDING){
            this.recordCompletedAt = null;
        }
        this.recordUpdatedAt = LocalDateTime.now();
    }

    public void setRecordScheduledDate(LocalDateTime recordScheduledDate) {
        this.recordScheduledDate = recordScheduledDate;
        this.recordUpdatedAt = LocalDateTime.now();
    }

}
