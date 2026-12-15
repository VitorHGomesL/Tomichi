package io.github.vitorhgomesl.tomichi.application.task.usecase.configuration;

import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import lombok.NonNull;
import org.springframework.stereotype.Service;

@Service
public class RemoveTaskDescriptionUseCase {

    private final TaskRepository repository;

    public RemoveTaskDescriptionUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(@NonNull TaskId taskId) {
        var task = repository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        task.removeDescription();

        repository.save(task);

        return TaskOutput.from(task);
    }
}