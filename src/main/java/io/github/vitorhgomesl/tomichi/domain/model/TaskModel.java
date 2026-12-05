package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.TaskId;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class TaskModel {
    private TaskId taskId;
    private final UserPerformerModel userPerformer;
    private final List<TaskRecordModel> taskRecordModel;
    private String taskTitle;
    private Optional<String> taskDescription;
    private final LocalDateTime taskCreatedAt;
    private LocalDate taskStartDate;
    private LocalDate taskEndDate;
    private boolean taskIsActive;
    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;
    private boolean taskSharedWithSupporters;

    public TaskModel(
            UserPerformerModel userPerformer,
            Optional<String> taskDescription,
            String taskTitle
            ) {
        this.taskId = new TaskId();
        this.userPerformer = userPerformer;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskRecordModel = new ArrayList<>();
        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;
    }

    //========GETTERS========

    public TaskId getTaskId() {
        return taskId;
    }

    public UserPerformerModel getUserPerformer() {
        return userPerformer;
    }

    public List<TaskRecordModel> getTaskRecord() {
        return List.copyOf(taskRecordModel);
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public Optional<String> getTaskDescription() {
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

    public void addTaskRecord(TaskRecordModel taskRecordModel) {
        this.taskRecordModel.add(taskRecordModel);
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public void setTaskDescription(Optional<String> taskDescription) {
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
