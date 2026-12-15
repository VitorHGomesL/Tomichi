package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import lombok.NonNull;

import java.time.LocalDateTime;

public record RescheduleTaskInput(
        @NonNull TaskId taskId,
        @NonNull LocalDateTime scheduledAt
) {
}