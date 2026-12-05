package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;

@Getter
// @Setter -- lembrar de criar os setters individualmente
public class TaskModel {
    private final TaskId taskId;
    private final UserPerformerModel userPerformer;

    private final List<TaskRecordModel> taskRecords = new LinkedList<>();

    private String taskTitle;
    private String taskDescription;

    private final LocalDateTime taskCreatedAt;


    private boolean taskIsActive;

    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;

    private boolean taskSharedWithSupporters;

    public TaskModel(
            UserPerformerModel userPerformer,
            String taskDescription,
            String taskTitle,
            LocalDateTime startDate,
            LocalDateTime endDate
            ) {




        this.taskId = new TaskId();
        this.userPerformer = userPerformer;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;


        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;

        createRecord(
                TaskStatus.PENDING,
                LocalDateTime.now().plusDays(1),
                null,
                startDate,
                endDate
        );

    }

    public List<TaskRecordModel> getTaskRecords() {
        return List.copyOf(taskRecords);
    }

    public TaskStatus getTaskStatus() {
        return taskRecords.getLast().taskStatus();
    }

    private TaskRecordModel createRecord(
            TaskStatus status,
            LocalDateTime scheduledDate,
            LocalDateTime conclusionDate,
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {
        Objects.requireNonNull(startDate);
        Objects.requireNonNull(status);
        Objects.requireNonNull(scheduledDate);
        Objects.requireNonNull(endDate);

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date."
            );
        }

        if (scheduledDate.isBefore(startDate) || scheduledDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "Scheduled date must be within the task period."
            );
        }
        TaskRecordModel record = new TaskRecordModel(
                taskRecords.size(),
                status,
                scheduledDate,
                LocalDateTime.now(),
                conclusionDate,
                startDate,
                endDate
        );

        taskRecords.add(record);

        return record;
    }

    public TaskRecordModel updateStatus(TaskStatus status) {

        if (status == getTaskStatus()) {
            throw new IllegalStateException(
                    "Task already has this status."
            );
        }

        LocalDateTime conclusionDate = status == TaskStatus.DONE
                ? LocalDateTime.now()
                : null;

        return createRecord(
                status,
                taskRecords.getLast().recordScheduledDate(),
                conclusionDate,
                taskRecords.getLast().taskStartDate(),
                taskRecords.getLast().taskEndDate()
        );
    }

    public TaskRecordModel rescheduleTask(LocalDateTime scheduledDate) {

        return createRecord(
                getTaskStatus(),
                scheduledDate,
                taskRecords.getLast().recordCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                taskRecords.getLast().taskEndDate()
        );
    }

    public TaskRecordModel changeStartDate(LocalDateTime startDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().recordCompletedAt(),
                startDate,
                taskRecords.getLast().taskEndDate()
                );
    }

    public TaskRecordModel changeEndDate(LocalDateTime endDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().recordCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                endDate
        );
    }


    public Optional<String> getTaskDescription() {
        return Optional.ofNullable(taskDescription);
    }
}
