package io.github.vitorhgomesl.tomichi.application.task.usecase.sharing;

import io.github.vitorhgomesl.tomichi.application.task.output.TaskOutput;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import lombok.NonNull;
import org.springframework.stereotype.Service;

@Service
public class ShareTaskWithSupportersUseCase {

    private final TaskRepository repository;

    public ShareTaskWithSupportersUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskOutput execute(@NonNull TaskId taskId) {
        var task = repository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        task.shareWithSupporters();

        repository.save(task);

        return TaskOutput.from(task);
    }
}