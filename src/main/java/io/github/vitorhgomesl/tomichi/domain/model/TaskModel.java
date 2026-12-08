package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import lombok.Getter;
import lombok.NonNull;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Represents a task assigned to a performer.
 *
 * <p>Manages task configuration, execution state and execution history.
 * Changes to the execution state generate new historical records,
 * preserving previously registered states.</p>
 *
 * <p>The current execution state is obtained from the latest record.
 * Configuration changes are applied directly to the task without
 * generating new historical records.</p>
 *
 * @see TaskRecordModel
 * @see UserPerformerModel
 * @see TaskStatus
 * @see TaskFrequency
 */
@Getter
public class TaskModel {

    private static final int MAX_TITLE_LENGTH = 100;
    private static final int MAX_DESCRIPTION_LENGTH = 800;


    // Task identity and history

    private final TaskId taskId;
    private final UserPerformerModel userPerformer;
    private final List<TaskRecordModel> taskRecords = new LinkedList<>();
    private final LocalDateTime taskCreatedAt;


    // Task mutable attributes

    private String taskTitle;
    private String taskDescription;
    private boolean taskIsActive;
    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;
    private boolean taskSharedWithSupporters;


    /**
     * Creates a task and initializes its execution history.
     *
     * <p>Tasks are initially active, private and configured
     * for a single execution. The initial execution status
     * is {@link TaskStatus#PENDING}.</p>
     *
     * <p>If no start date is provided, the current date and time
     * are used. The initial planned completion date is set to
     * one day after the start date.</p>
     *
     * @param userPerformer the performer responsible for the task
     * @param taskTitle the task title
     * @param taskDescription the optional task description
     * @param startDate the planned start date, or null to use the current time
     *
     * @throws NullPointerException if the performer or title is null
     * @throws IllegalArgumentException if the title or provided description
     *                                  is blank or exceeds its character limit
     */
    public TaskModel(
            @NonNull UserPerformerModel userPerformer,
            @NonNull String taskTitle,
            String taskDescription,
            LocalDateTime startDate
    ) {
        this.userPerformer = userPerformer;
        changeTaskTitle(taskTitle);

        if (taskDescription != null) {
            changeTaskDescription(taskDescription);
        }

        if (startDate == null) {
            startDate = LocalDateTime.now();
        }

        this.taskId = new TaskId();
        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;

        createRecord(
                TaskStatus.PENDING,
                startDate.plusDays(1),
                null,
                startDate
        );
    }


    // Task configuration getters

    /**
     * Returns the optional task description.
     *
     * @return an Optional containing the description,
     *         or an empty Optional if no description exists
     */
    public Optional<String> getTaskDescription() {
        return Optional.ofNullable(taskDescription);
    }


    // Task execution state and history getters

    /**
     * Returns an unmodifiable snapshot of the task execution history.
     *
     * <p>Records are ordered by insertion, from the initial
     * record to the most recent one.</p>
     *
     * @return an unmodifiable list of task records
     */
    public List<TaskRecordModel> getTaskRecords() {
        return List.copyOf(taskRecords);
    }

    /**
     * Returns the creation date of the most recent execution record.
     *
     * <p>Configuration changes do not affect this date.</p>
     *
     * @return the last execution state update date
     */
    public LocalDateTime getTaskUpdatedAt() {
        return taskRecords.getLast().recordCreatedAt();
    }

    /**
     * Returns the planned completion date of the current execution.
     *
     * @return the planned completion date
     */
    public LocalDateTime getTaskScheduledAt() {
        return taskRecords.getLast().taskScheduledAt();
    }

    /**
     * Returns the current execution status.
     *
     * @return the status of the latest task record
     */
    public TaskStatus getTaskStatus() {
        return taskRecords.getLast().taskStatus();
    }

    /**
     * Returns the planned start date of the current execution.
     *
     * @return the planned start date
     */
    public LocalDateTime getStartDate() {
        return taskRecords.getLast().taskStartDate();
    }

    /**
     * Returns the actual completion date of the current execution.
     *
     * <p>The actual completion date may differ from the planned
     * completion date, allowing early or late completion.</p>
     *
     * @return the actual completion date, or null if the
     *         current execution is not completed
     */
    public LocalDateTime getTaskCompletedAt() {
        return taskRecords.getLast().taskCompletedAt();
    }


    // Execution history management

    /**
     * Validates and registers a new execution state.
     *
     * <p>Each record represents a snapshot of the task execution state.
     * The newly created record becomes the current execution state,
     * while all previous records are preserved.</p>
     *
     * <p>Record identifiers are generated sequentially based on
     * the current history size, starting from zero.</p>
     *
     * @param status the execution status
     * @param scheduledAt the planned completion date
     * @param completedAt the actual completion date, or null if incomplete
     * @param startDate the planned start date
     *
     * @return the newly created task record
     *
     * @throws NullPointerException if status, scheduledAt or startDate is null
     * @throws IllegalArgumentException if the completion date is inconsistent
     *                                  with the execution status, or if the
     *                                  planned completion precedes the start date
     */
    @NonNull
    private TaskRecordModel createRecord(
            @NonNull TaskStatus status,
            @NonNull LocalDateTime scheduledAt,
            LocalDateTime completedAt,
            @NonNull LocalDateTime startDate
    ) {
        if (status == TaskStatus.DONE && completedAt == null) {
            throw new IllegalArgumentException(
                    "Completed tasks must have a completion date."
            );
        }

        if (status != TaskStatus.DONE && completedAt != null) {
            throw new IllegalArgumentException(
                    "Only completed tasks can have a completion date."
            );
        }

        if (scheduledAt.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Scheduled date cannot be before start date."
            );
        }

        TaskRecordModel record = new TaskRecordModel(
                taskRecords.size(),
                status,
                scheduledAt,
                LocalDateTime.now(),
                completedAt,
                startDate
        );

        taskRecords.add(record);

        return record;
    }


    // Task execution state transitions

    /**
     * Changes the execution status by creating a new historical record.
     *
     * <p>Changing the status to {@link TaskStatus#DONE} registers
     * the current date and time as the actual completion date.</p>
     *
     * <p>Changing to any other status clears the current completion
     * date without modifying previous records.</p>
     *
     * @param status the new execution status
     *
     * @return the newly created task record
     *
     * @throws NullPointerException if the status is null
     * @throws IllegalStateException if the task already has
     *                               the requested status
     */
    public TaskRecordModel changeTaskStatus(TaskStatus status) {

        if (status == getTaskStatus()) {
            throw new IllegalStateException(
                    "Task already has this status."
            );
        }

        LocalDateTime completedAt = status == TaskStatus.DONE
                ? LocalDateTime.now()
                : null;

        return createRecord(
                status,
                getTaskScheduledAt(),
                completedAt,
                getStartDate()
        );
    }

    /**
     * Changes the planned completion date of the current execution.
     *
     * <p>Creates a new historical record while preserving
     * the remaining execution state attributes.</p>
     *
     * @param scheduledAt the new planned completion date
     *
     * @return the newly created task record
     *
     * @throws NullPointerException if the planned completion date is null
     * @throws IllegalArgumentException if the planned completion date
     *                                  is before the start date
     */
    public TaskRecordModel rescheduleTask(LocalDateTime scheduledAt) {

        return createRecord(
                getTaskStatus(),
                scheduledAt,
                getTaskCompletedAt(),
                getStartDate()
        );
    }

    /**
     * Changes the planned start date of the current execution.
     *
     * <p>Creates a new historical record while preserving
     * the remaining execution state attributes.</p>
     *
     * @param startDate the new planned start date
     *
     * @return the newly created task record
     *
     * @throws NullPointerException if the start date is null
     * @throws IllegalArgumentException if the new start date
     *                                  is after the planned completion date
     */
    public TaskRecordModel changeStartDate(LocalDateTime startDate) {

        return createRecord(
                getTaskStatus(),
                getTaskScheduledAt(),
                getTaskCompletedAt(),
                startDate
        );
    }


    // Task configuration management

    public boolean isActive() {
        return this.taskIsActive;
    }

    /**
     * Changes the task title after normalization and validation.
     *
     * <p>Leading and trailing whitespace is removed before validation.</p>
     *
     * @param newTitle the new task title
     *
     * @throws NullPointerException if the title is null
     * @throws IllegalArgumentException if the title is blank
     *                                  or exceeds 100 characters
     */
    public void changeTaskTitle(@NonNull String newTitle) {

        newTitle = newTitle.strip();

        if (newTitle.isBlank()) {
            throw new IllegalArgumentException(
                    "Task title cannot be blank."
            );
        }

        if (newTitle.length() > MAX_TITLE_LENGTH) {
            throw new IllegalArgumentException(
                    "Task title cannot exceed 100 characters."
            );
        }

        this.taskTitle = newTitle;
    }

    /**
     * Changes the task description after normalization and validation.
     *
     * <p>Leading and trailing whitespace is removed before validation.
     * To remove the current description, use {@link #removeDescription()}.</p>
     *
     * @param newDescription the new task description
     *
     * @throws NullPointerException if the description is null
     * @throws IllegalArgumentException if the description is blank
     *                                  or exceeds 800 characters
     */
    public void changeTaskDescription(@NonNull String newDescription) {

        newDescription = newDescription.strip();

        if (newDescription.isBlank()) {
            throw new IllegalArgumentException(
                    "Task description cannot be blank."
            );
        }

        if (newDescription.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException(
                    "Task description cannot exceed 800 characters."
            );
        }

        this.taskDescription = newDescription;
    }

    /**
     * Removes the current task description.
     */
    public void removeDescription() {
        this.taskDescription = null;
    }

    /**
     * Activates the task without changing its execution status or history.
     */
    public void activateTask() {
        this.taskIsActive = true;
    }

    /**
     * Deactivates the task without changing its execution status or history.
     */
    public void deactivateTask() {
        this.taskIsActive = false;
    }

    /**
     * Enables the task sharing configuration for supporters.
     */
    public void shareWithSupporters() {
        this.taskSharedWithSupporters = true;
    }

    /**
     * Disables the task sharing configuration for supporters.
     */
    public void makePrivate() {
        this.taskSharedWithSupporters = false;
    }

    /**
     * Changes the task execution frequency.
     *
     * <p>This operation does not generate new occurrences
     * or modify the existing execution history.</p>
     *
     * @param newFrequency the new execution frequency
     *
     * @throws NullPointerException if the frequency is null
     */
    public void changeFrequency(@NonNull TaskFrequency newFrequency) {
        this.taskFrequency = newFrequency;
    }

}