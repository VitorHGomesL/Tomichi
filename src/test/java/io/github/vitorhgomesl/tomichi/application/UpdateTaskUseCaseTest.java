package io.github.vitorhgomesl.tomichi.application;

import io.github.vitorhgomesl.tomichi.application.input.UpdateTaskInput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import io.github.vitorhgomesl.tomichi.domain.exception.TaskNotFoundException;
import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import io.github.vitorhgomesl.tomichi.domain.model.UserPerformerModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateTaskUseCaseTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private UpdateTaskUseCase useCase;

    private TaskModel task;
    private LocalDateTime originalStart;
    private LocalDateTime originalScheduled;

    @BeforeEach
    void setUp() {
        originalStart = LocalDateTime.of(2026, 12, 10, 9, 0);
        originalScheduled = originalStart.plusDays(2);

        var performer = new UserPerformerModel(
                UUID.randomUUID(),
                "Lucas",
                "lucas@email.com"
        );

        task = new TaskModel(performer, "Estudar Spring", "Revisar UseCases", originalStart);
        task.rescheduleTask(originalScheduled);
    }

    @Test
    void shouldCompleteTaskAndPreservePlannedDates() {
        givenTaskCanBeSaved();

        var input = new UpdateTaskInput(
                task.getTaskId(),
                Optional.of(TaskStatus.DONE),
                Optional.empty(),
                Optional.empty()
        );

        var output = useCase.execute(input);

        assertNotNull(output);
        assertEquals(TaskStatus.DONE, task.getTaskStatus());
        assertNotNull(task.getTaskCompletedAt());
        assertEquals(originalStart, task.getStartDate());
        assertEquals(originalScheduled, task.getTaskScheduledAt());
        verify(repository).save(task);
    }

    @Test
    void shouldMoveBothDatesForward() {
        givenTaskCanBeSaved();

        var newStart = originalStart.plusDays(5);
        var newScheduled = originalScheduled.plusDays(5);
        var input = new UpdateTaskInput(
                task.getTaskId(),
                Optional.empty(),
                Optional.of(newScheduled),
                Optional.of(newStart)
        );

        useCase.execute(input);

        assertEquals(newStart, task.getStartDate());
        assertEquals(newScheduled, task.getTaskScheduledAt());
        verify(repository).save(task);
    }

    @Test
    void shouldMoveBothDatesBackward() {
        givenTaskCanBeSaved();

        var newStart = originalStart.minusDays(5);
        var newScheduled = originalScheduled.minusDays(5);
        var input = new UpdateTaskInput(
                task.getTaskId(),
                Optional.empty(),
                Optional.of(newScheduled),
                Optional.of(newStart)
        );

        useCase.execute(input);

        assertEquals(newStart, task.getStartDate());
        assertEquals(newScheduled, task.getTaskScheduledAt());
        verify(repository).save(task);
    }

    @Test
    void shouldRejectInvalidDatesWithoutChangingTaskHistory() {
        when(repository.findById(task.getTaskId())).thenReturn(Optional.of(task));
        var historyBefore = task.getTaskRecords();

        var input = new UpdateTaskInput(
                task.getTaskId(),
                Optional.of(TaskStatus.DONE),
                Optional.of(originalScheduled),
                Optional.of(originalScheduled.plusDays(1))
        );

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));

        assertEquals(historyBefore, task.getTaskRecords());
        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldThrowWhenTaskDoesNotExist() {
        var id = task.getTaskId();
        when(repository.findById(id)).thenReturn(Optional.empty());

        var input = new UpdateTaskInput(
                id,
                Optional.of(TaskStatus.DONE),
                Optional.empty(),
                Optional.empty()
        );

        assertThrows(TaskNotFoundException.class, () -> useCase.execute(input));

        verify(repository, never()).save(any());
    }

    private void givenTaskCanBeSaved() {
        when(repository.findById(task.getTaskId())).thenReturn(Optional.of(task));
        when(repository.save(task)).thenReturn(task);
    }
}