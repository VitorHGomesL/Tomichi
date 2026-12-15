package io.github.vitorhgomesl.tomichi.application.task.usecase.execution;

import io.github.vitorhgomesl.tomichi.application.task.input.RescheduleTaskInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskRecordOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RescheduleTaskUseCase {

    private final TaskRepository repository;

    public RescheduleTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskRecordOutput execute(RescheduleTaskInput input) {
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        var record = task.rescheduleTask(input.scheduledAt());

        repository.save(task);

        return TaskRecordOutput.from(record);
    }
}