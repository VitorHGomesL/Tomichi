package io.github.vitorhgomesl.tomichi.application.task.usecase.configuration;

import io.github.vitorhgomesl.tomichi.application.task.input.ChangeTaskDescriptionInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ChangeTaskDescriptionUseCase {

    private final TaskRepository repository;

    public ChangeTaskDescriptionUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(ChangeTaskDescriptionInput input) {
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        task.changeTaskDescription(input.newDescription());

        repository.save(task);

        return TaskOutput.from(task);
    }
}