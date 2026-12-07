package io.github.vitorhgomesl.tomichi.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.model.*;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskModelTest {

    private UserPerformerModel userPerformer;
    private TaskModel task;
    private UserSupporterModel userSupporter;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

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
        endDate = startDate.plusDays(8);

        task = new TaskModel(
                userPerformer,
                "Realizar Teste da aplicação",
                "Implementar testes unitários no Tomichi",
                startDate,
                null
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
        assertNull(task.getRecordCompletedAt());
    }

    @Test
    void shouldStartWithoutEndDate() {
        assertNull(task.getEndDate());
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
    void shouldPreserveProvidedEndDate() {
        TaskModel taskWithEndDate = new TaskModel(
                userPerformer,
                "Tarefa com prazo",
                "Descrição da tarefa",
                startDate,
                endDate
        );

        assertEquals(endDate, taskWithEndDate.getEndDate());
    }

    @Test
    void shouldAllowNullEndDate() {
        LocalDateTime newScheduledDate = startDate.plusYears(1);

        assertDoesNotThrow(
                () -> task.rescheduleTask(newScheduledDate)
        );

        assertNull(task.getEndDate());

        assertEquals(
                newScheduledDate,
                task.getRecordScheduledDate()
        );
    }

    @Test
    void shouldAllowNullDescription() {
        TaskModel taskWithoutDescription = new TaskModel(
                userPerformer,
                "Tarefa sem descrição",
                null,
                startDate,
                null
        );

        assertTrue(taskWithoutDescription.getTaskDescription().isEmpty());
    }


    // Testes de alteração de estado

    @Test
    void shouldChangeStatusToDone() {
        task.setTaskStatus(TaskStatus.DONE);

        assertEquals(TaskStatus.DONE, task.getTaskStatus());
    }

    @Test
    void shouldSetCompletionDateWhenDone() {
        task.setTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getRecordCompletedAt());
    }

    @Test
    void shouldChangeBackToPending() {
        task.setTaskStatus(TaskStatus.DONE);
        task.setTaskStatus(TaskStatus.PENDING);

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldClearCompletionDateWhenReturningToPending() {
        task.setTaskStatus(TaskStatus.DONE);
        task.setTaskStatus(TaskStatus.PENDING);

        assertNull(task.getRecordCompletedAt());
    }

    @Test
    void shouldRejectSameStatus() {
        task.setTaskStatus(TaskStatus.DONE);

        assertThrows(
                IllegalStateException.class,
                () -> task.setTaskStatus(TaskStatus.DONE)
        );
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(
                NullPointerException.class,
                () -> task.setTaskStatus(null)
        );
    }

    @Test
    void shouldUpdateDateWhenChangingStatus() {
        LocalDateTime previousUpdateDate = task.getRecordUpdatedAt();

        TaskRecordModel newRecord = task.setTaskStatus(TaskStatus.DONE);

        assertFalse(
                task.getRecordUpdatedAt().isBefore(previousUpdateDate)
        );

        assertEquals(
                newRecord.recordCreatedAt(),
                task.getRecordUpdatedAt()
        );
    }

    @Test
    void shouldUpdateScheduledDate() {
        LocalDateTime scheduledDate = startDate.plusDays(4);

        task.rescheduleTask(scheduledDate);

        assertEquals(scheduledDate, task.getRecordScheduledDate());
    }

    @Test
    void shouldUpdateDateWhenChangingScheduledDate() {
        LocalDateTime previousUpdateDate = task.getRecordUpdatedAt();

        TaskRecordModel newRecord =
                task.rescheduleTask(startDate.plusDays(4));

        assertFalse(
                task.getRecordUpdatedAt().isBefore(previousUpdateDate)
        );

        assertEquals(
                newRecord.recordCreatedAt(),
                task.getRecordUpdatedAt()
        );
    }

    @Test
    void shouldPreserveStatusWhenInvalidChangeOccurs() {
        assertThrows(
                NullPointerException.class,
                () -> task.setTaskStatus(null)
        );

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenStatusIsRepeated() {
        task.setTaskStatus(TaskStatus.DONE);

        LocalDateTime originalDate = task.getTaskCompletedAt();

        assertThrows(
                IllegalStateException.class,
                () -> task.setTaskStatus(TaskStatus.DONE)
        );

        assertEquals(originalDate, task.getRecordCompletedAt());
    }

    @Test
    void shouldHaveCreationDate() {
        assertNotNull(task.getLastRecordCreationDate());
    }


    // Testes de histórico de registros

    @Test
    void shouldCreateNewRecordWhenChangingStatus() {
        int previousSize = task.getTaskRecords().size();

        task.setTaskStatus(TaskStatus.DONE);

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
    void shouldCreateNewRecordWhenChangingEndDate() {
        int previousSize = task.getTaskRecords().size();

        task.changeEndDate(endDate);

        assertEquals(
                previousSize + 1,
                task.getTaskRecords().size()
        );

        assertEquals(endDate, task.getEndDate());
    }

    @Test
    void shouldPreservePreviousRecord() {
        TaskRecordModel previousRecord =
                task.getTaskRecords().getLast();

        task.setTaskStatus(TaskStatus.DONE);

        TaskRecordModel firstRecord =
                task.getTaskRecords().getFirst();

        assertEquals(previousRecord, firstRecord);

        assertEquals(TaskStatus.PENDING, firstRecord.taskStatus());

        assertNull(firstRecord.recordCompletedAt());
    }

    @Test
    void shouldPreserveRecordHistory() {
        TaskRecordModel firstRecord =
                task.getTaskRecords().getLast();

        TaskRecordModel secondRecord =
                task.setTaskStatus(TaskStatus.DONE);

        TaskRecordModel thirdRecord =
                task.rescheduleTask(startDate.plusDays(4));

        TaskRecordModel fourthRecord =
                task.setTaskStatus(TaskStatus.PENDING);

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
                () -> task.setTaskStatus(TaskStatus.PENDING)
        );

        assertEquals(previousSize, task.getTaskRecords().size());

        assertThrows(
                NullPointerException.class,
                () -> task.setTaskStatus(null)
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
        task.setTaskStatus(TaskStatus.DONE);
        task.setTaskStatus(TaskStatus.PENDING);
        task.rescheduleTask(startDate.plusDays(4));

        List<TaskRecordModel> records = task.getTaskRecords();

        for (int i = 0; i < records.size(); i++) {
            assertEquals(i, records.get(i).recordId());
        }
    }

    @Test
    void shouldReturnLatestRecordStatus() {
        task.setTaskStatus(TaskStatus.DONE);
        task.setTaskStatus(TaskStatus.PENDING);
        task.setTaskStatus(TaskStatus.WAITING);

        TaskRecordModel lastRecord =
                task.getTaskRecords().getLast();

        assertEquals(lastRecord.taskStatus(), task.getTaskStatus());

        assertEquals(TaskStatus.WAITING, task.getTaskStatus());
    }


    // Testes de preservação de atributos

    @Test
    void shouldPreserveDatesWhenChangingStatus() {
        task.changeEndDate(endDate);

        LocalDateTime previousStartDate = task.getStartDate();
        LocalDateTime previousEndDate = task.getEndDate();
        LocalDateTime previousScheduledDate = task.getRecordScheduledDate();

        task.setTaskStatus(TaskStatus.DONE);

        assertEquals(previousStartDate, task.getStartDate());

        assertEquals(previousEndDate, task.getEndDate());

        assertEquals(
                previousScheduledDate,
                task.getRecordScheduledDate()
        );
    }

    @Test
    void shouldPreserveStatusWhenRescheduling() {
        task.setTaskStatus(TaskStatus.WAITING);

        TaskStatus previousStatus = task.getTaskStatus();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(previousStatus, task.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenRescheduling() {
        task.setTaskStatus(TaskStatus.DONE);

        LocalDateTime previousCompletionDate =
                task.getRecordCompletedAt();

        task.rescheduleTask(startDate.plusDays(4));

        assertEquals(
                previousCompletionDate,
                task.getRecordCompletedAt()
        );
    }

    @Test
    void shouldPreserveEndDateWhenChangingStartDate() {
        task.changeEndDate(endDate);

        LocalDateTime previousEndDate = task.getEndDate();

        task.changeStartDate(startDate.plusHours(1));

        assertEquals(previousEndDate, task.getEndDate());
    }

    @Test
    void shouldPreserveStartDateWhenChangingEndDate() {
        LocalDateTime previousStartDate = task.getStartDate();

        task.changeEndDate(endDate);

        assertEquals(previousStartDate, task.getStartDate());
    }

    @Test
    void shouldPreserveTaskCreationDateAfterChanges() {
        LocalDateTime originalCreationDate = task.getTaskCreatedAt();

        task.setTaskStatus(TaskStatus.DONE);
        task.rescheduleTask(startDate.plusDays(4));
        task.changeStartDate(startDate.plusHours(1));
        task.changeEndDate(endDate);

        assertEquals(
                originalCreationDate,
                task.getTaskCreatedAt()
        );
    }


    // Testes de validação das datas

    @Test
    void shouldRejectEndDateBeforeStartDate() {
        LocalDateTime invalidEndDate = startDate.minusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> task.changeEndDate(invalidEndDate)
        );
    }

    @Test
    void shouldRejectScheduledDateBeforeStartDate() {
        LocalDateTime invalidScheduledDate = startDate.minusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> task.rescheduleTask(invalidScheduledDate)
        );
    }

    @Test
    void shouldRejectScheduledDateAfterEndDate() {
        task.changeEndDate(endDate);

        LocalDateTime invalidScheduledDate = endDate.plusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> task.rescheduleTask(invalidScheduledDate)
        );
    }

    @Test
    void shouldAllowScheduledDateEqualsStartDate() {
        assertDoesNotThrow(
                () -> task.rescheduleTask(startDate)
        );

        assertEquals(startDate, task.getRecordScheduledDate());
    }

    @Test
    void shouldAllowScheduledDateEqualsEndDate() {
        task.changeEndDate(endDate);

        assertDoesNotThrow(
                () -> task.rescheduleTask(endDate)
        );

        assertEquals(endDate, task.getRecordScheduledDate());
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
    void shouldAllowRemovingEndDate() {
        task.changeEndDate(endDate);

        assertNotNull(task.getEndDate());

        task.changeEndDate(null);

        assertNull(task.getEndDate());
    }

    @Test
    void shouldPreserveDatesWhenInvalidChangeOccurs() {
        task.changeEndDate(endDate);

        LocalDateTime previousStartDate = task.getStartDate();
        LocalDateTime previousEndDate = task.getEndDate();
        LocalDateTime previousScheduledDate = task.getRecordScheduledDate();

        int previousRecordCount = task.getTaskRecords().size();

        assertThrows(
                IllegalArgumentException.class,
                () -> task.changeEndDate(startDate.minusDays(1))
        );

        assertEquals(previousStartDate, task.getStartDate());

        assertEquals(previousEndDate, task.getEndDate());

        assertEquals(
                previousScheduledDate,
                task.getRecordScheduledDate()
        );

        assertEquals(
                previousRecordCount,
                task.getTaskRecords().size()
        );
    }


    // Testes de alteração de status

    @Test
    void shouldChangeStatusToWaiting() {
        task.setTaskStatus(TaskStatus.WAITING);

        assertEquals(TaskStatus.WAITING, task.getTaskStatus());
    }

    @Test
    void shouldChangeStatusToPaused() {
        task.setTaskStatus(TaskStatus.PAUSED);

        assertEquals(TaskStatus.PAUSED, task.getTaskStatus());
    }

    @Test
    void shouldResumePausedTask() {
        task.setTaskStatus(TaskStatus.PAUSED);
        task.setTaskStatus(TaskStatus.PENDING);

        assertEquals(TaskStatus.PENDING, task.getTaskStatus());
    }

    @Test
    void shouldClearCompletionDateWhenPaused() {
        task.setTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getRecordCompletedAt());

        task.setTaskStatus(TaskStatus.PAUSED);

        assertNull(task.getRecordCompletedAt());
    }

    @Test
    void shouldClearCompletionDateWhenWaiting() {
        task.setTaskStatus(TaskStatus.DONE);

        assertNotNull(task.getRecordCompletedAt());

        task.setTaskStatus(TaskStatus.WAITING);

        assertNull(task.getRecordCompletedAt());
    }

    @Test
    void shouldRegisterNewCompletionDateWhenCompletedAgain() {
        TaskRecordModel firstCompletionRecord =
                task.setTaskStatus(TaskStatus.DONE);

        LocalDateTime firstCompletionDate =
                task.getRecordCompletedAt();

        assertNotNull(firstCompletionDate);

        task.setTaskStatus(TaskStatus.PENDING);

        assertNull(task.getRecordCompletedAt());

        LocalDateTime pendingRecordDate =
                task.getLastRecordCreationDate();

        task.setTaskStatus(TaskStatus.DONE);

        LocalDateTime secondCompletionDate =
                task.getRecordCompletedAt();

        assertNotNull(secondCompletionDate);

        assertFalse(
                secondCompletionDate.isBefore(pendingRecordDate)
        );

        assertEquals(
                firstCompletionDate,
                firstCompletionRecord.recordCompletedAt()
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
        task.setTaskStatus(TaskStatus.DONE);
        task.setTaskStatus(TaskStatus.PENDING);
        task.rescheduleTask(startDate.plusDays(4));
        task.changeEndDate(endDate);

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
        task.setTaskStatus(TaskStatus.DONE);

        LocalDateTime completionDate = task.getRecordCompletedAt();

        assertNotNull(completionDate);

        assertFalse(
                completionDate.isBefore(task.getTaskCreatedAt())
        );
    }
}