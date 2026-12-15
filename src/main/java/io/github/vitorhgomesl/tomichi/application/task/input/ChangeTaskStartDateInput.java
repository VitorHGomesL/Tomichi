package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import lombok.NonNull;

import java.time.LocalDateTime;

public record ChangeTaskStartDateInput(
        @NonNull TaskId taskId,
        @NonNull LocalDateTime startDate
) {
}
