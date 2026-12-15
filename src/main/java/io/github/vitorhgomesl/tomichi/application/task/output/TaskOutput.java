package io.github.vitorhgomesl.tomichi.application.task.output;

import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import io.github.vitorhgomesl.tomichi.domain.model.TaskRecordModel;
import io.github.vitorhgomesl.tomichi.domain.model.UserPerformerModel;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public record TaskOutput(
        String taskId,
        UserPerformerModel userPerformer,
        String taskTitle,
        Optional<String> taskDescription,
        String taskCreatedAt,
        String taskUpdatedAt,
        String taskStartDate,
        String taskScheduledAt,
        String taskCompletedAt,
        String taskStatus,
        boolean taskIsActive,
        String taskFrequency,
        Set<String> weeklyTaskFrequency,
        boolean taskSharedWithSupporters,
        List<TaskRecordModel> taskRecords
) {

    public static TaskOutput from(TaskModel task) {
        return new TaskOutput(
                task.getTaskId().toString(),
                task.getUserPerformer(),
                task.getTaskTitle(),
                task.getTaskDescription(),
                formatDate(task.getTaskCreatedAt()),
                formatDate(task.getTaskUpdatedAt()),
                formatDate(task.getStartDate()),
                formatDate(task.getTaskScheduledAt()),
                formatDate(task.getTaskCompletedAt()),
                task.getTaskStatus().name(),
                task.isActive(),
                task.getTaskFrequency().name(),
                task.getWeeklyTaskFrequency()
                        .stream()
                        .map(DayOfWeek::name)
                        .collect(Collectors.toUnmodifiableSet()),
                task.isTaskSharedWithSupporters(),
                task.getTaskRecords()
        );
    }

    private static String formatDate(LocalDateTime date) {
        return date == null ? null : date.toString();
    }
}