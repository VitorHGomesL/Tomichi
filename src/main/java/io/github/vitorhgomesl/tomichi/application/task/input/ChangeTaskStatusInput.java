package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import lombok.NonNull;

public record ChangeTaskStatusInput(
        @NonNull TaskId taskId,
        @NonNull TaskStatus taskStatus
) {
}
