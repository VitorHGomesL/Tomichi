package io.github.vitorhgomesl.tomichi.application;

import io.github.vitorhgomesl.tomichi.application.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;

public class GetTaskByIdUseCase {
    private final TaskRepository repository;

    public GetTaskByIdUseCase(TaskRepository repository){
        this.repository = repository;
    }


    public TaskOutput execute(TaskId id){
        return repository.findById(id)
                .map(TaskOutput::from)
                .orElseThrow();
    }
}
