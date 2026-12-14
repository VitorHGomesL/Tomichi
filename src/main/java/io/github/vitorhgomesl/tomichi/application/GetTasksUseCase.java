package io.github.vitorhgomesl.tomichi.application;

import io.github.vitorhgomesl.tomichi.application.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;

import java.util.List;

public class GetTasksUseCase {
    private final TaskRepository repository;

    public GetTasksUseCase(TaskRepository repository){
        this.repository = repository;
    }


    public List<TaskOutput> execute(){
        return repository.findAll()
                .stream()
                .map(TaskOutput::from)
                .toList();
    }
}
