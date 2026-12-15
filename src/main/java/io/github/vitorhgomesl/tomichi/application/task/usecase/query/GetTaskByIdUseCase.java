package io.github.vitorhgomesl.tomichi.application.task.usecase.query;

import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {
    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository){
        this.repository = repository;
    }


    public TaskOutput execute(TaskId id){
        return repository.findById(id)
                .map(TaskOutput::from)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
}
