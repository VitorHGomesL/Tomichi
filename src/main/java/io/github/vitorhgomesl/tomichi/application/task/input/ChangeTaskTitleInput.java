package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import lombok.NonNull;

public record ChangeTaskTitleInput(
        @NonNull TaskId taskId,
        @NonNull String newTitle
) {
}