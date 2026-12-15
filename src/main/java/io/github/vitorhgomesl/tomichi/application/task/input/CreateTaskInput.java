package io.github.vitorhgomesl.tomichi.application.task.input;

import io.github.vitorhgomesl.tomichi.domain.model.UserPerformerModel;

import java.time.LocalDateTime;

public record CreateTaskInput(
        UserPerformerModel userPerformer,
        String taskTitle,
        String TaskDescription,
        LocalDateTime startdate) {
}
