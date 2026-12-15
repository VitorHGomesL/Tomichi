package io.github.vitorhgomesl.tomichi.application.task.usecase.lifecycle;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DeleteTaskUseCase {
    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void execute(TaskId id){
        if(repository.findById(id).isEmpty()){
            throw new TaskNotFoundException(id);
        }

        repository.delete(id);
    }
}
