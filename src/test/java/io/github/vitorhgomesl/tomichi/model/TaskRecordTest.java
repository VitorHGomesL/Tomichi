package io.github.vitorhgomesl.tomichi.model;

import io.github.vitorhgomesl.tomichi.enums.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;


class TaskRecordTest {

    private UserPerformer userPerformer;
    private Task task;
    private TaskRecord taskRecord;
    private UserSupporter userSupporter;

    @BeforeEach
    void setUp() {
        userPerformer = new UserPerformer(
                UUID.randomUUID(),
                "Lucas",
                "lucas@email.com"
        );
        userSupporter = new UserSupporter(
                UUID.randomUUID(),
                "Psicologo alfredo",
                "alfredopsicologo@email.com"
        );
        SupportRelationship supportRelationship = new SupportRelationship(
                userPerformer,
                userSupporter);
        task = new Task(userPerformer, "Testar aplicação");
        taskRecord = new TaskRecord(task);
    }

    @Test
    void shouldStartWithPendingStatus() {
        assertEquals(TaskStatus.PENDING, taskRecord.getTaskStatus());
    }

    @Test
    void shouldStartWithoutCompletionDate() {
        assertNull(taskRecord.getRecordCompletedAt());
    }

    @Test
    void shouldChangeStatusToDone(){
        taskRecord.setTaskStatus(TaskStatus.DONE);
        assertEquals(TaskStatus.DONE, taskRecord.getTaskStatus());
    }

    @Test
    void shouldSetCompletionDateWhenDone(){
        taskRecord.setTaskStatus(TaskStatus.DONE);
        assertNotNull(taskRecord.getRecordCompletedAt());
    }

    @Test
    void shouldChangeBackToPending(){
        taskRecord.setTaskStatus(TaskStatus.DONE);
        taskRecord.setTaskStatus(TaskStatus.PENDING);
        assertEquals(TaskStatus.PENDING, taskRecord.getTaskStatus());
    }
    @Test
    void shouldClearCompletionDateWhenReturningToPending(){
        taskRecord.setTaskStatus(TaskStatus.DONE);
        taskRecord.setTaskStatus(TaskStatus.PENDING);
        assertNull(taskRecord.getRecordCompletedAt());
    }
    @Test
    void shouldRejectSameStatus() {
        taskRecord.setTaskStatus(TaskStatus.DONE);

        assertThrows(IllegalStateException.class,
                () -> taskRecord.setTaskStatus(TaskStatus.DONE));
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(NullPointerException.class,
                () -> taskRecord.setTaskStatus(null));
    }

    @Test
    void shouldUpdateDateWhenChangingStatus() {
        taskRecord.setTaskStatus(TaskStatus.DONE);

        assertNotNull(taskRecord.getRecordUpdatedAt());
    }

    @Test
    void shouldUpdateScheduledDate() {
        LocalDateTime scheduledDate = LocalDateTime.now().plusDays(1);

        taskRecord.setRecordScheduledDate(scheduledDate);

        assertEquals(scheduledDate, taskRecord.getRecordScheduledDate());
    }

    @Test
    void shouldUpdateDateWhenChangingScheduledDate() {
        taskRecord.setRecordScheduledDate(LocalDateTime.now().plusDays(1));

        assertNotNull(taskRecord.getRecordUpdatedAt());
    }

    @Test
    void shouldPreserveStatusWhenInvalidChangeOccurs() {
        assertThrows(NullPointerException.class,
                () -> taskRecord.setTaskStatus(null));

        assertEquals(TaskStatus.PENDING, taskRecord.getTaskStatus());
    }

    @Test
    void shouldPreserveCompletionDateWhenStatusIsRepeated() {
        taskRecord.setTaskStatus(TaskStatus.DONE);

        LocalDateTime originalDate = taskRecord.getRecordCompletedAt();

        assertThrows(IllegalStateException.class,
                () -> taskRecord.setTaskStatus(TaskStatus.DONE));

        assertEquals(originalDate, taskRecord.getRecordCompletedAt());
    }

    @Test
    void shouldBeAssociatedWithCorrectTask() {
        assertSame(task, taskRecord.getTask());
    }

    @Test
    void shouldHaveCreationDate() {
        assertNotNull(taskRecord.getRecordCreatedAt());
    }

    @Test
    void shouldStartWithoutUpdateDate() {
        assertNull(taskRecord.getRecordUpdatedAt());
    }
}