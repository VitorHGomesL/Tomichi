package io.github.vitorhgomesl.tomichi.domain;

import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    TaskModel save(TaskModel task);
    List<TaskModel> FindAll();
    Optional<TaskModel> findById(TaskId id);
    void delete(TaskId id);
}
