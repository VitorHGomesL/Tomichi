package io.github.vitorhgomesl.tomichi.infrastructure.repository;

import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryTaskRepository implements TaskRepository {
    private final Map<TaskId, TaskModel> storage = new HashMap<>();

    @Override
    public TaskModel save(TaskModel task) {
        storage.put(task.getTaskId(), task);
        return task;
    }

    @Override
    public List<TaskModel> FindAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<TaskModel> findById(TaskId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void delete(TaskId id) {
        storage.remove(id);
    }
}
