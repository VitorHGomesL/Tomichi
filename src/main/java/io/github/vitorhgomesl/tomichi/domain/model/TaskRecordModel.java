package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;

import java.time.LocalDateTime;

public record TaskRecordModel(
    int recordId,
    TaskStatus taskStatus,
    LocalDateTime taskScheduledAt,
    LocalDateTime recordCreatedAt,
    LocalDateTime taskCompletedAt,
    LocalDateTime taskStartDate
){
}
