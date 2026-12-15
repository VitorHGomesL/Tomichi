package io.github.vitorhgomesl.tomichi.application.task.usecase.configuration;

import io.github.vitorhgomesl.tomichi.application.task.input.ChangeTaskFrequencyInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ChangeTaskFrequencyUseCase {

    private final TaskRepository repository;

    public ChangeTaskFrequencyUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(ChangeTaskFrequencyInput input) {
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        task.changeFrequency(input.newFrequency());

        repository.save(task);

        return TaskOutput.from(task);
    }
}