package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import jakarta.annotation.Nonnull;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;


// @Setter -- lembrar de criar os setters individualmente
@Getter
public class TaskModel {
    private final TaskId taskId;
    private final UserPerformerModel userPerformer;

    private final List<TaskRecordModel> taskRecords = new LinkedList<>();

    private String taskTitle;
    private String taskDescription;

    private final LocalDateTime taskCreatedAt;


    private boolean taskIsActive;

    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;

    private boolean taskSharedWithSupporters;

    public TaskModel(
            UserPerformerModel userPerformer,
            String taskTitle,
            String taskDescription,
            LocalDateTime startDate,
            LocalDateTime endDate
            ) {

        this.taskId = new TaskId();
        this.userPerformer = userPerformer;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;


        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;

        createRecord(
                TaskStatus.PENDING,
                LocalDateTime.now().plusDays(1),
                null,
                startDate,
                endDate
        );

    }

    public LocalDateTime getRecordCompletedAt(){
        return taskRecords.getLast().recordCompletedAt();
    }

    /*
    * Getters e Setters de TaskRecodModel
    * o TaskRecordModel é um mero registro das alterçaões da Task, para o usuário final,
    * os atributos são da própria task, cada alteração na Task gera um novo TaskRecordModel,
    * entretanto, como os valores relevantes para as operações são do estado ATUAL da task,
    * os getters pegam o atributo do último TaskRecordModel disponível, e os setters criam
    * um novo TaskRecordModel para registrar a alteração.
    */

   public LocalDateTime getRecordUpdatedAt(){
        return taskRecords.getLast().recordCreatedAt();
   }

    public LocalDateTime getRecordScheduledDate(){
        return taskRecords.getLast().recordScheduledDate();
    }

    public TaskStatus getTaskStatus() {
        return taskRecords.getLast().taskStatus();
    }

    public List<TaskRecordModel> getTaskRecords() {
        return List.copyOf(taskRecords);
    }

    public LocalDateTime getStartDate(){
       return taskRecords.getLast().taskStartDate();
    }

    public LocalDateTime getEndDate(){
        return taskRecords.getLast().taskEndDate();
    }
    public LocalDateTime getLastRecordCreationDate(){
       return taskRecords.getLast().recordCreatedAt();
    }

    public LocalDateTime getTaskCompletedAt(){
       return taskRecords.getLast().recordCompletedAt();
    }
    @NonNull
    private TaskRecordModel createRecord(
            /*Todos os valores de entrada devem ser NonNull, pois no record inicial, ele
            * já é preenchido com os valores, e a task só pode ser alterada com a criação
            * de um novo record, que por sua vez toma os valores antigos para o que não foi
            * recebido (dado que não foi alterado).
            *
            * conclusionDate e endDate podem ser Null pois não necessariamente o usuário
            * precisa as inserir, as demais recebem valores padrão.
            */
            @NonNull TaskStatus status,
            @NonNull LocalDateTime scheduledDate,
            LocalDateTime conclusionDate,
            @NonNull LocalDateTime startDate,
            LocalDateTime endDate
    ) {

        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date."
            );
        }

        if (scheduledDate.isBefore(startDate) ||
                (endDate != null && scheduledDate.isAfter(endDate))) {
            throw new IllegalArgumentException(
                    "Scheduled date must be within the task period."
            );
        }

        TaskRecordModel record = new TaskRecordModel(
                taskRecords.size(),
                status,
                scheduledDate,
                LocalDateTime.now(),
                conclusionDate,
                startDate,
                endDate
        );

        taskRecords.add(record);

        return record;
    }

    public TaskRecordModel setTaskStatus(TaskStatus status) {

        if (status == getTaskStatus()) {
            throw new IllegalStateException(
                    "Task already has this status."
            );
        }

        LocalDateTime conclusionDate = status == TaskStatus.DONE
                ? LocalDateTime.now()
                : null;

        return createRecord(
                status,
                taskRecords.getLast().recordScheduledDate(),
                conclusionDate,
                taskRecords.getLast().taskStartDate(),
                taskRecords.getLast().taskEndDate()
        );
    }

    public TaskRecordModel rescheduleTask(LocalDateTime scheduledDate) {

        return createRecord(
                getTaskStatus(),
                scheduledDate,
                taskRecords.getLast().recordCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                taskRecords.getLast().taskEndDate()
        );
    }

    public TaskRecordModel changeStartDate(LocalDateTime startDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().recordCompletedAt(),
                startDate,
                taskRecords.getLast().taskEndDate()
                );
    }

    public TaskRecordModel changeEndDate(LocalDateTime endDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().recordCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                endDate
        );
    }

    public Optional<String> getTaskDescription() {
        return Optional.ofNullable(taskDescription);
    }

    public boolean isActive(){
       return this.taskIsActive;
    }



}
