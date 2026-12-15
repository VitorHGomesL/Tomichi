package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import lombok.NonNull;

public record ChangeTaskDescriptionInput(
        @NonNull TaskId taskId,
        @NonNull String newDescription
) {
}