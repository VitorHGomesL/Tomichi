package io.github.vitorhgomesl.tomichi.model;

import io.github.vitorhgomesl.tomichi.enums.TaskFrequency;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Task {
    private Long taskId;
    private final UserPerformer userPerformer;
    private final List<TaskRecord> taskRecord;
    private String taskTitle;
    private String taskDescription;
    private final LocalDateTime taskCreatedAt;
    private LocalDate taskStartDate;
    private LocalDate taskEndDate;
    private boolean taskIsActive;
    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;
    private boolean taskSharedWithSupporters;

    public Task(
            UserPerformer userPerformer,
            String taskTitle
            ) {
        this.userPerformer = userPerformer;
        this.taskTitle = taskTitle;
        this.taskRecord = new ArrayList<>();
        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;
    }

    //========GETTERS========

    public Long getTaskId() {
        return taskId;
    }

    public UserPerformer getUserPerformer() {
        return userPerformer;
    }

    public List<TaskRecord> getTaskRecord() {
        return List.copyOf(taskRecord);
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public LocalDateTime getTaskCreatedAt() {
        return taskCreatedAt;
    }

    public LocalDate getTaskStartDate() {
        return taskStartDate;
    }

    public LocalDate getTaskEndDate() {
        return taskEndDate;
    }

    public boolean getTaskIsActive() {
        return taskIsActive;
    }

    public TaskFrequency getTaskFrequency() {
        return taskFrequency;
    }

    public Set<DayOfWeek> getWeeklyTaskFrequency() {
        return Set.copyOf(weeklyTaskFrequency);
    }

    public boolean getTaskSharedWithSupporters() {
        return taskSharedWithSupporters;
    }

    //========SETTERS========

    public void addTaskRecord(TaskRecord taskRecord) {
        this.taskRecord.add(taskRecord);
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public void setTaskStartDate(LocalDate taskStartDate) {
        this.taskStartDate = taskStartDate;
    }

    public void setTaskEndDate(LocalDate taskEndDate) {
        this.taskEndDate = taskEndDate;
    }

    public void setTaskIsActive(boolean taskIsActive) {
        this.taskIsActive = taskIsActive;
    }

    public void setTaskFrequency(TaskFrequency taskFrequency) {
        this.taskFrequency = taskFrequency;
    }

    public void setWeeklyTaskFrequency(Set<DayOfWeek> weeklyTaskFrequency) {
        this.weeklyTaskFrequency = Set.copyOf(weeklyTaskFrequency);
    }

    public void setTaskSharedWithSupporters(boolean taskSharedWithSupporters) {
        this.taskSharedWithSupporters = taskSharedWithSupporters;
    }
}
