package io.github.vitorhgomesl.tomichi.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.model.*;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskModelTest {

    private UserPerformerModel userPerformer;
    private TaskModel task;
    private UserSupporterModel userSupporter;

    private LocalDateTime startDate;

    @BeforeEach
    void setUp() {
        userPerformer = new UserPerformerModel(
                UUID.randomUUID(),
                "Lucas",
                "lucas@email.com"
        );

        userSupporter = new UserSupporterModel(
                UUID.randomUUID(),
                "Psicologo alfredo",
                "alfredopsicologo@email.com"
        );

        SupportRelationshipModel supportRelationshipModel =
                new SupportRelationshipModel(
                        userPerformer,
                        userSupporter
                );

        startDate = LocalDateTime.now().minusDays(1);

        task = new TaskModel(
                userPerformer,
                "Realizar Teste da aplicação",
                "Implementar testes unitários no Tomichi",
                startDate
        );
    }

    /*
     * Implementação inicial dos testes de criação de TaskRecordModel,
     * como explicado no arquivo da TaskModel, ambos são essencialmente
     * a mesma coisa, a distinção ocorre somente por motivos técnicos e
     * a classe TaskRecordModel não nasce se não por intermédio da TaskModel,
     * razão pela qual todos os testes estão centralizados aqui.
     */


    // Testes de inicialização

    @Test
    void shouldStartWithPendingStatus() {
        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldStartWithoutCompletionDate() {
        assertNull(task.getTaskCompletedAt());
    }

    @Test
    void shouldDefaultScheduledDateToOneDayAfterStartDate() {
        assertEquals(startDate.plusDays(1), task.getTaskScheduledAt());
    }

    @Test
    void shouldStartWithOneRecord() {
        assertEquals(1, task.getTaskRecords().size());
    }

    @Test
    void shouldStartAsActive() {
        assertTrue(task.isActive());
    }

    @Test
    void shouldStartWithOnetimeFrequency() {
        assertEquals(TaskFrequency.ONETIME, task.getTaskFrequency());
    }

    @Test
    void shouldStartWithoutWeeklyFrequency() {
        assertTrue(task.getWeeklyTaskFrequency().isEmpty());
    }

    @Test
    void shouldStartAsPrivate() {
        assertFalse(task.isTaskSharedWithSupporters());
    }

    @Test
    void shouldPreserveProvidedStartDate() {
        assertEquals(startDate, task.getStartDate());
    }

    @Test
    void shouldDefaultStartDateWhenNull() {
        LocalDateTime beforeCreation = LocalDateTime.now();

        TaskModel taskWithoutStartDate = new TaskModel(
                userPerformer,
                "Tarefa sem início informado",
                "Descrição da tarefa",
                null
        );

        LocalDateTime afterCreation = LocalDateTime.now();
        LocalDateTime actualStartDate = taskWithoutStartDate.getStartDate();

        assertNotNull(actualStartDate);
        assertFalse(actualStartDate.isBefore(beforeCreation));
        assertFalse(actualStartDate.isAfter(afterCreation));

        assertEquals(
                actualStartDate.plusDays(1),
                taskWithoutStartDate.getTaskScheduledAt()
        );
    }

    @Test
    void shouldAllowCompletionBeforeScheduledDate() {
        LocalDateTime scheduledDate = startDate.plusDays(4);

        task.rescheduleTask(scheduledDate);
        task.changeTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getTaskCompletedAt());

        assertTrue(
                task.getTaskCompletedAt().isBefore(scheduledDate)
        );

        assertEquals(scheduledDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldAllowNullDescription() {
        TaskModel taskWithoutDescription = new TaskModel(
                userPerformer,
                "Tarefa sem descrição",
                null,
                startDate
        );

        assertTrue(taskWithoutDescription.getTaskDescription().isEmpty());
    }


    // Testes de alteração de estado

    @Test
    void shouldChangeStatusToDone() {
        task.changeTaskStatus(TaskStatus.DONE);

        assertEquals(TaskStatus.DONE, task.getTaskStatus());
    }

    @Test
    void shouldSetCompletionDateWhenDone() {
        task.changeTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getTaskCompletedAt());
    }

    @Test
    void shouldChangeBackToPending() {
        task.changeTaskStatus(TaskStatus.DONE);
        task.changeTaskStatus(TaskStatus.PENDING);

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldClearCompletionDateWhenReturningToPending() {
        task.changeTaskStatus(TaskStatus.DONE);
        task.changeTaskStatus(TaskStatus.PENDING);

        assertNull(task.getTaskCompletedAt());
    }

    @Test
    void shouldRejectSameStatus() {
        task.changeTaskStatus(TaskStatus.DONE);

        assertThrows(
                IllegalStateException.class,
                () -> task.changeTaskStatus(TaskStatus.DONE)
        );
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(
                NullPointerException.class,
                () -> task.changeTaskStatus(null)
        );
    }

    @Test
    void shouldUpdateDateWhenChangingStatus() {
        LocalDateTime previousUpdateDate = task.getTaskUpdatedAt();

        TaskRecordModel newRecord =
                task.changeTaskStatus(TaskStatus.DONE);

        assertFalse(
                task.getTaskUpdatedAt().isBefore(previousUpdateDate)
        );

        assertEquals(
                newRecord.recordCreatedAt(),
                task.getTaskUpdatedAt()
        );
    }

    @Test
    void shouldUpdateScheduledDate() {
        LocalDateTime scheduledDate = startDate.plusDays(4);

        task.rescheduleTask(scheduledDate);

        assertEquals(scheduledDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldUpdateDateWhenChangingScheduledDate() {
        LocalDateTime previousUpdateDate = task.getTaskUpdatedAt();

        TaskRecordModel newRecord =
                task.rescheduleTask(startDate.plusDays(4));

        assertFalse(
                task.getTaskUpdatedAt().isBefore(previousUpdateDate)
        );

        assertEquals(
                newRecord.recordCreatedAt(),
                task.getTaskUpdatedAt()
        );
    }

    @Test
    void shouldPreserveStatusWhenInvalidChangeOccurs() {
        assertThrows(
                NullPointerException.class,
                () -> task.changeTaskStatus(null)
        );

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenStatusIsRepeated() {
        task.changeTaskStatus(TaskStatus.DONE);

        LocalDateTime originalDate = task.getTaskCompletedAt();

        assertThrows(
                IllegalStateException.class,
                () -> task.changeTaskStatus(TaskStatus.DONE)
        );

        assertEquals(originalDate, task.getTaskCompletedAt());
    }

    @Test
    void shouldHaveCreationDate() {
        assertNotNull(task.getTaskUpdatedAt());
    }


    // Testes de histórico de registros

    @Test
    void shouldCreateNewRecordWhenChangingStatus() {
        int previousSize = task.getTaskRecords().size();

        task.changeTaskStatus(TaskStatus.DONE);

        assertEquals(
                previousSize + 1,
                task.getTaskRecords().size()
        );
    }

    @Test
    void shouldCreateNewRecordWhenRescheduling() {
        int previousSize = task.getTaskRecords().size();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(
                previousSize + 1,
                task.getTaskRecords().size()
        );
    }

    @Test
    void shouldCreateNewRecordWhenChangingStartDate() {
        int previousSize = task.getTaskRecords().size();

        LocalDateTime newStartDate = startDate.plusHours(1);

        task.changeStartDate(newStartDate);

        assertEquals(
                previousSize + 1,
                task.getTaskRecords().size()
        );

        assertEquals(newStartDate, task.getStartDate());
    }

    @Test
    void shouldPreservePreviousRecord() {
        TaskRecordModel previousRecord =
                task.getTaskRecords().getLast();

        task.changeTaskStatus(TaskStatus.DONE);

        TaskRecordModel firstRecord =
                task.getTaskRecords().getFirst();

        assertEquals(previousRecord, firstRecord);

        assertEquals(TaskStatus.PENDING, firstRecord.taskStatus());

        assertNull(firstRecord.taskCompletedAt());
    }

    @Test
    void shouldPreserveRecordHistory() {
        TaskRecordModel firstRecord =
                task.getTaskRecords().getLast();

        TaskRecordModel secondRecord =
                task.changeTaskStatus(TaskStatus.DONE);

        TaskRecordModel thirdRecord =
                task.rescheduleTask(startDate.plusDays(4));

        TaskRecordModel fourthRecord =
                task.changeTaskStatus(TaskStatus.PENDING);

        List<TaskRecordModel> expectedRecords = List.of(
                firstRecord,
                secondRecord,
                thirdRecord,
                fourthRecord
        );

        assertEquals(expectedRecords, task.getTaskRecords());
    }

    @Test
    void shouldRejectExternalRecordListModification() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> task.getTaskRecords().clear()
        );

        assertEquals(1, task.getTaskRecords().size());
    }

    @Test
    void shouldNotCreateRecordWhenOperationFails() {
        int previousSize = task.getTaskRecords().size();

        assertThrows(
                IllegalStateException.class,
                () -> task.changeTaskStatus(TaskStatus.PENDING)
        );

        assertEquals(previousSize, task.getTaskRecords().size());

        assertThrows(
                NullPointerException.class,
                () -> task.changeTaskStatus(null)
        );

        assertEquals(previousSize, task.getTaskRecords().size());

        assertThrows(
                IllegalArgumentException.class,
                () -> task.rescheduleTask(startDate.minusDays(1))
        );

        assertEquals(previousSize, task.getTaskRecords().size());
    }

    @Test
    void shouldGenerateSequentialRecordIds() {
        task.changeTaskStatus(TaskStatus.DONE);
        task.changeTaskStatus(TaskStatus.PENDING);
        task.rescheduleTask(startDate.plusDays(4));

        List<TaskRecordModel> records = task.getTaskRecords();

        for (int i = 0; i < records.size(); i++) {
            assertEquals(i, records.get(i).recordId());
        }
    }

    @Test
    void shouldReturnLatestRecordStatus() {
        task.changeTaskStatus(TaskStatus.DONE);
        task.changeTaskStatus(TaskStatus.PENDING);
        task.changeTaskStatus(TaskStatus.WAITING);

        TaskRecordModel lastRecord =
                task.getTaskRecords().getLast();

        assertEquals(lastRecord.taskStatus(), task.getTaskStatus());

        assertEquals(TaskStatus.WAITING, task.getTaskStatus());
    }


    // Testes de preservação de atributos

    @Test
    void shouldPreserveDatesWhenChangingStatus() {
        LocalDateTime previousStartDate = task.getStartDate();
        LocalDateTime previousScheduledDate = task.getTaskScheduledAt();

        task.changeTaskStatus(TaskStatus.DONE);

        assertEquals(previousStartDate, task.getStartDate());

        assertEquals(previousScheduledDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldPreserveStatusWhenRescheduling() {
        task.changeTaskStatus(TaskStatus.WAITING);

        TaskStatus previousStatus = task.getTaskStatus();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(previousStatus, task.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenRescheduling() {
        task.changeTaskStatus(TaskStatus.DONE);

        LocalDateTime previousCompletionDate =
                task.getTaskCompletedAt();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(
                previousCompletionDate,
                task.getTaskCompletedAt()
        );
    }

    @Test
    void shouldPreserveScheduledDateWhenChangingStartDate() {
        LocalDateTime previousScheduledDate = task.getTaskScheduledAt();

        task.changeStartDate(startDate.plusHours(1));

        assertEquals(
                previousScheduledDate,
                task.getTaskScheduledAt()
        );
    }

    @Test
    void shouldPreserveStartDateWhenRescheduling() {
        LocalDateTime previousStartDate = task.getStartDate();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(previousStartDate, task.getStartDate());
    }

    @Test
    void shouldPreserveTaskCreationDateAfterChanges() {
        LocalDateTime originalCreationDate = task.getTaskCreatedAt();

        task.changeTaskStatus(TaskStatus.DONE);
        task.rescheduleTask(startDate.plusDays(4));
        task.changeStartDate(startDate.plusHours(1));

        assertEquals(
                originalCreationDate,
                task.getTaskCreatedAt()
        );
    }


    // Testes de validação das datas

    @Test
    void shouldRejectScheduledDateBeforeStartDate() {
        LocalDateTime invalidScheduledDate = startDate.minusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> task.rescheduleTask(invalidScheduledDate)
        );
    }

    @Test
    void shouldRejectStartDateAfterScheduledDate() {
        LocalDateTime invalidStartDate =
                task.getTaskScheduledAt().plusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> task.changeStartDate(invalidStartDate)
        );
    }

    @Test
    void shouldAllowScheduledDateEqualsStartDate() {
        assertDoesNotThrow(
                () -> task.rescheduleTask(startDate)
        );

        assertEquals(startDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldAllowStartDateEqualsScheduledDate() {
        LocalDateTime scheduledDate = task.getTaskScheduledAt();

        assertDoesNotThrow(
                () -> task.changeStartDate(scheduledDate)
        );

        assertEquals(scheduledDate, task.getStartDate());

        assertEquals(scheduledDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldRejectNullScheduledDate() {
        assertThrows(
                NullPointerException.class,
                () -> task.rescheduleTask(null)
        );
    }

    @Test
    void shouldRejectNullStartDate() {
        assertThrows(
                NullPointerException.class,
                () -> task.changeStartDate(null)
        );
    }

    @Test
    void shouldAllowCompletionAfterScheduledDate() {
        LocalDateTime scheduledDate = startDate.plusHours(1);

        task.rescheduleTask(scheduledDate);
        task.changeTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getTaskCompletedAt());

        assertTrue(
                task.getTaskCompletedAt().isAfter(scheduledDate)
        );

        assertEquals(scheduledDate, task.getTaskScheduledAt());
    }

    @Test
    void shouldPreserveDatesWhenInvalidChangeOccurs() {
        LocalDateTime previousStartDate = task.getStartDate();
        LocalDateTime previousScheduledDate = task.getTaskScheduledAt();

        int previousRecordCount = task.getTaskRecords().size();

        assertThrows(
                IllegalArgumentException.class,
                () -> task.rescheduleTask(previousStartDate.minusDays(1))
        );

        assertEquals(previousStartDate, task.getStartDate());

        assertEquals(previousScheduledDate, task.getTaskScheduledAt());

        assertEquals(previousRecordCount, task.getTaskRecords().size());

        assertThrows(
                IllegalArgumentException.class,
                () -> task.changeStartDate(previousScheduledDate.plusDays(1))
        );

        assertEquals(previousStartDate, task.getStartDate());

        assertEquals(previousScheduledDate, task.getTaskScheduledAt());

        assertEquals(previousRecordCount, task.getTaskRecords().size());
    }


    // Testes de alteração de status

    @Test
    void shouldChangeStatusToWaiting() {
        task.changeTaskStatus(TaskStatus.WAITING);

        assertEquals(TaskStatus.WAITING, task.getTaskStatus());
    }

    @Test
    void shouldChangeStatusToPaused() {
        task.changeTaskStatus(TaskStatus.PAUSED);

        assertEquals(TaskStatus.PAUSED, task.getTaskStatus());
    }

    @Test
    void shouldResumePausedTask() {
        task.changeTaskStatus(TaskStatus.PAUSED);
        task.changeTaskStatus(TaskStatus.PENDING);

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldClearCompletionDateWhenPaused() {
        task.changeTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getTaskCompletedAt());

        task.changeTaskStatus(TaskStatus.PAUSED);

        assertNull(task.getTaskCompletedAt());
    }

    @Test
    void shouldClearCompletionDateWhenWaiting() {
        task.changeTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getTaskCompletedAt());

        task.changeTaskStatus(TaskStatus.WAITING);

        assertNull(task.getTaskCompletedAt());
    }

    @Test
    void shouldRegisterNewCompletionDateWhenCompletedAgain() {
        TaskRecordModel firstCompletionRecord =
                task.changeTaskStatus(TaskStatus.DONE);

        LocalDateTime firstCompletionDate =
                task.getTaskCompletedAt();

        assertNotNull(firstCompletionDate);

        task.changeTaskStatus(TaskStatus.PENDING);

        assertNull(task.getTaskCompletedAt());

        LocalDateTime pendingRecordDate =
                task.getTaskUpdatedAt();

        task.changeTaskStatus(TaskStatus.DONE);

        LocalDateTime secondCompletionDate =
                task.getTaskCompletedAt();

        assertNotNull(secondCompletionDate);

        assertFalse(
                secondCompletionDate.isBefore(pendingRecordDate)
        );

        assertEquals(
                firstCompletionDate,
                firstCompletionRecord.taskCompletedAt()
        );
    }


    // Testes de consistência temporal

    @Test
    void shouldCreateFirstRecordAtOrAfterTaskCreation() {
        LocalDateTime taskCreationDate = task.getTaskCreatedAt();

        LocalDateTime recordCreationDate =
                task.getTaskRecords().getFirst().recordCreatedAt();

        assertFalse(
                recordCreationDate.isBefore(taskCreationDate)
        );
    }

    @Test
    void shouldPreserveChronologicalOrderOfRecords() {
        task.changeTaskStatus(TaskStatus.DONE);
        task.changeTaskStatus(TaskStatus.PENDING);
        task.rescheduleTask(startDate.plusDays(4));
        task.changeStartDate(startDate.plusHours(1));

        List<TaskRecordModel> records = task.getTaskRecords();

        for (int i = 1; i < records.size(); i++) {
            LocalDateTime previousRecordDate =
                    records.get(i - 1).recordCreatedAt();

            LocalDateTime currentRecordDate =
                    records.get(i).recordCreatedAt();

            assertFalse(
                    currentRecordDate.isBefore(previousRecordDate)
            );
        }
    }

    @Test
    void shouldRegisterCompletionDateAtOrAfterTaskCreation() {
        task.changeTaskStatus(TaskStatus.DONE);

        LocalDateTime completionDate = task.getTaskCompletedAt();

        assertNotNull(completionDate);

        assertFalse(
                completionDate.isBefore(task.getTaskCreatedAt())
        );
    }
}