package io.github.vitorhgomesl.tomichi.application.task.usecase.creation;

import io.github.vitorhgomesl.tomichi.application.task.input.CreateTaskInput;
import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import jakarta.annotation.Nonnull;
import org.springframework.stereotype.Service;


@Service
public class CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(@Nonnull CreateTaskInput input){
        var task = new TaskModel(
                input.userPerformer(),
                input.taskTitle(),
                input.TaskDescription(),
                input.startdate()
        );
        var saved = repository.save(task);

        return TaskOutput.from(saved);
    }

}
