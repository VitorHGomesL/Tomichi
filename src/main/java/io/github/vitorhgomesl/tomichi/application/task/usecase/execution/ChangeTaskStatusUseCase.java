package io.github.vitorhgomesl.tomichi.application.task.usecase.execution;

import io.github.vitorhgomesl.tomichi.application.task.input.ChangeTaskStatusInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskRecordOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ChangeTaskStatusUseCase {

    private final TaskRepository repository;

    public ChangeTaskStatusUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskRecordOutput execute(ChangeTaskStatusInput input){
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        var record = task.changeTaskStatus(input.taskStatus());

        repository.save(task);

        return TaskRecordOutput.from(record);
    }

}
