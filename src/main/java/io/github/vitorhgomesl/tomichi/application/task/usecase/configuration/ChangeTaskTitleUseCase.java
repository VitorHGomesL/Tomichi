package io.github.vitorhgomesl.tomichi.application.task.usecase.configuration;

import io.github.vitorhgomesl.tomichi.application.task.input.ChangeTaskTitleInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ChangeTaskTitleUseCase {

    private final TaskRepository repository;

    public ChangeTaskTitleUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(ChangeTaskTitleInput input) {
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        task.changeTaskTitle(input.newTitle());

        repository.save(task);

        return TaskOutput.from(task);
    }
}