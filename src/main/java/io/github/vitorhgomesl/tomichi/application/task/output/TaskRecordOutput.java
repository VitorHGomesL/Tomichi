package io.github.vitorhgomesl.tomichi.application.task.output;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import io.github.vitorhgomesl.tomichi.domain.model.TaskRecordModel;

import java.time.LocalDateTime;

public record TaskRecordOutput(
       int recordId,
       TaskStatus taskStatus,
       LocalDateTime taskScheduledAt,
       LocalDateTime recordCreatedAt,
       LocalDateTime taskCompletedAt,
       LocalDateTime taskStartDate
) {

    public static TaskRecordOutput from(TaskRecordModel record) {
        return new TaskRecordOutput(
                record.recordId(),
                record.taskStatus(),
                record.taskScheduledAt(),
                record.recordCreatedAt(),
                record.taskCompletedAt(),
                record.taskStartDate()
        );
    }
}
