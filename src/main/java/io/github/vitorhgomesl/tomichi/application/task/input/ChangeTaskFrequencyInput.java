package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import lombok.NonNull;

public record ChangeTaskFrequencyInput(
        @NonNull TaskId taskId,
        @NonNull TaskFrequency newFrequency
) {
}