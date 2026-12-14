package io.github.vitorhgomesl.tomichi.application;

import io.github.vitorhgomesl.tomichi.application.input.UpdateTaskInput;
import io.github.vitorhgomesl.tomichi.application.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import io.github.vitorhgomesl.tomichi.domain.model.TaskRecordModel;
import lombok.NonNull;

import java.time.LocalDateTime;

public class UpdateTaskUseCase {

    private final TaskRepository repository;

    public UpdateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskOutput execute(@NonNull UpdateTaskInput input) {
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        var currentStartDate = task.getStartDate();
        var currentScheduledAt = task.getTaskScheduledAt();
        var startDate = input.startDate().orElse(currentStartDate);
        var scheduledAt = input.scheduledAt().orElse(currentScheduledAt);

        if (scheduledAt.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Scheduled date cannot be before start date."
            );
        }

        if (startDate.isAfter(currentScheduledAt)) {
            task.rescheduleTask(scheduledAt);
            task.changeStartDate(startDate);
        } else {
            if (!startDate.equals(currentStartDate)) {
                task.changeStartDate(startDate);
            }
            if (!scheduledAt.equals(currentScheduledAt)) {
                task.rescheduleTask(scheduledAt);
            }
        }

        var status = input.status().orElse(task.getTaskStatus());
        if (status != task.getTaskStatus()) {
            task.changeTaskStatus(status);
        }

        return TaskOutput.from(repository.save(task));
    }



}
