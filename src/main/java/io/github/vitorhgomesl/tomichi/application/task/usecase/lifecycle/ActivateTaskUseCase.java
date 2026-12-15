package io.github.vitorhgomesl.tomichi.application.task.usecase.lifecycle;

import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import lombok.NonNull;
import org.springframework.stereotype.Service;

@Service
public class ActivateTaskUseCase {

    private final TaskRepository repository;

    public ActivateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(@NonNull TaskId taskId) {
        var task = repository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        task.activateTask();

        repository.save(task);

        return TaskOutput.from(task);
    }
}