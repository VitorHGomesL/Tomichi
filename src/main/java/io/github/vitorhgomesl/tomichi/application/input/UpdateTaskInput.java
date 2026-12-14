package io.github.vitorhgomesl.tomichi.application.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import lombok.NonNull;

import java.time.LocalDateTime;
import java.util.Optional;

public record UpdateTaskInput (
        @NonNull TaskId taskId,
        Optional<TaskStatus> status,
        Optional<LocalDateTime> scheduledAt,
        Optional<LocalDateTime> startDate
) {



}
