package io.github.vitorhgomesl.tomichi.model;

import io.github.vitorhgomesl.tomichi.domain.model.*;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;


class TaskModelRecordTest {

    private UserPerformerModel userPerformer;
    private TaskModel task;
    private TaskRecordModel taskRecordModel;
    private UserSupporterModel userSupporter;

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
        SupportRelationshipModel supportRelationshipModel = new SupportRelationshipModel(
                userPerformer,
                userSupporter);
        task = new TaskModel(userPerformer, Optional.of("Testando aplicação aaaaaaa"), "Testar aplicações!");
        taskRecordModel = new TaskRecordModel(task);
    }

    @Test
    void shouldStartWithPendingStatus() {
        assertEquals(TaskStatus.PENDING, taskRecordModel.getTaskStatus());
    }

    @Test
    void shouldStartWithoutCompletionDate() {
        assertNull(taskRecordModel.getRecordCompletedAt());
    }

    @Test
    void shouldChangeStatusToDone(){
        taskRecordModel.setTaskStatus(TaskStatus.DONE);
        assertEquals(TaskStatus.DONE, taskRecordModel.getTaskStatus());
    }

    @Test
    void shouldSetCompletionDateWhenDone(){
        taskRecordModel.setTaskStatus(TaskStatus.DONE);
        assertNotNull(taskRecordModel.getRecordCompletedAt());
    }

    @Test
    void shouldChangeBackToPending(){
        taskRecordModel.setTaskStatus(TaskStatus.DONE);
        taskRecordModel.setTaskStatus(TaskStatus.PENDING);
        assertEquals(TaskStatus.PENDING, taskRecordModel.getTaskStatus());
    }
    @Test
    void shouldClearCompletionDateWhenReturningToPending(){
        taskRecordModel.setTaskStatus(TaskStatus.DONE);
        taskRecordModel.setTaskStatus(TaskStatus.PENDING);
        assertNull(taskRecordModel.getRecordCompletedAt());
    }
    @Test
    void shouldRejectSameStatus() {
        taskRecordModel.setTaskStatus(TaskStatus.DONE);

        assertThrows(IllegalStateException.class,
                () -> taskRecordModel.setTaskStatus(TaskStatus.DONE));
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(NullPointerException.class,
                () -> taskRecordModel.setTaskStatus(null));
    }

    @Test
    void shouldUpdateDateWhenChangingStatus() {
        taskRecordModel.setTaskStatus(TaskStatus.DONE);

        assertNotNull(taskRecordModel.getRecordUpdatedAt());
    }

    @Test
    void shouldUpdateScheduledDate() {
        LocalDateTime scheduledDate = LocalDateTime.now().plusDays(1);

        taskRecordModel.setRecordScheduledDate(scheduledDate);

        assertEquals(scheduledDate, taskRecordModel.getRecordScheduledDate());
    }

    @Test
    void shouldUpdateDateWhenChangingScheduledDate() {
        taskRecordModel.setRecordScheduledDate(LocalDateTime.now().plusDays(1));

        assertNotNull(taskRecordModel.getRecordUpdatedAt());
    }

    @Test
    void shouldPreserveStatusWhenInvalidChangeOccurs() {
        assertThrows(NullPointerException.class,
                () -> taskRecordModel.setTaskStatus(null));

        assertEquals(TaskStatus.PENDING, taskRecordModel.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenStatusIsRepeated() {
        taskRecordModel.setTaskStatus(TaskStatus.DONE);

        LocalDateTime originalDate = taskRecordModel.getRecordCompletedAt();

        assertThrows(IllegalStateException.class,
                () -> taskRecordModel.setTaskStatus(TaskStatus.DONE));

        assertEquals(originalDate, taskRecordModel.getRecordCompletedAt());
    }

    @Test
    void shouldBeAssociatedWithCorrectTask() {
        assertSame(task, taskRecordModel.getTask());
    }

    @Test
    void shouldHaveCreationDate() {
        assertNotNull(taskRecordModel.getRecordCreatedAt());
    }

    @Test
    void shouldStartWithoutUpdateDate() {
        assertNull(taskRecordModel.getRecordUpdatedAt());
    }
}