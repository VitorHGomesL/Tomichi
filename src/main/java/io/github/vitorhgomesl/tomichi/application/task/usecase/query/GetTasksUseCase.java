package io.github.vitorhgomesl.tomichi.application.task.usecase.query;

import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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
