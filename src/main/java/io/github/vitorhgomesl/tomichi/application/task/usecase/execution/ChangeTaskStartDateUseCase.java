package io.github.vitorhgomesl.tomichi.application.task.usecase.execution;

import io.github.vitorhgomesl.tomichi.application.task.input.ChangeTaskStartDateInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskRecordOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ChangeTaskStartDateUseCase {

    private final TaskRepository repository;

    public ChangeTaskStartDateUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public TaskRecordOutput execute(ChangeTaskStartDateInput input){
        var task = repository.findById(input.taskId())
                .orElseThrow(() -> new TaskNotFoundException(input.taskId()));

        var record = task.changeStartDate(input.startDate());

        repository.save(task);

        return TaskRecordOutput.from(record);
    }
}
