package io.github.vitorhgomesl.tomichi.domain.model;

import io.github.vitorhgomesl.tomichi.domain.enums.TaskFrequency;
import io.github.vitorhgomesl.tomichi.domain.TaskId;
import io.github.vitorhgomesl.tomichi.domain.enums.TaskStatus;
import lombok.Getter;
import lombok.NonNull;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.*;


// @Setter -- lembrar de criar os setters individualmente
@Getter
public class TaskModel {

    private static final int MAX_TITLE_LENGTH = 100;
    private static final int MAX_DESCRIPTION_LENGTH = 800;
    //Task Essential Attributes
    private final TaskId taskId;
    private final UserPerformerModel userPerformer;
    private final List<TaskRecordModel> taskRecords = new LinkedList<>();
    private final LocalDateTime taskCreatedAt;


    //Task Adaptative Atributes (TaskRecordAtributes)

    private String taskTitle;
    private String taskDescription;
    private boolean taskIsActive;
    private TaskFrequency taskFrequency;
    private Set<DayOfWeek> weeklyTaskFrequency;
    private boolean taskSharedWithSupporters;


    /*
    * CONSTRUTOR DA CLASSE TASKMODEL
    * Recebe como parâmetros:
    * 1 - Usuário vinculado (userPerformer)
    * 2 - Título da tarefa (taskTitle)
    * 3 - Descrição da tarefa (taskDescription)
    * 4 - Data de ínicio da tarefa (startDate) | (Não é necessariamente a data de criação)
    *
    * Define como valores padrões:
    *
    * 5 - Id da Task (taskId) | Recebe um UUID para identificação da task, vindo do
    * metodo default da classe TaskId,
    *
    * 6 - Frequência semanal da task (weeklyTaskFrequency) | array vazio, podendo ter
    *     os valores dos dias da semana, iniciando vazio ( [] )
    *
    * 7 - Frequência de realização da task (taskFrequency) | inicia como ONETIME
    *
    * 8 - Data de cadastro da tarefa (taskCreatedAt) | recebe o horário em que a classe
    *     foi criada (LocalDateTime.now())
    *
    * 9 - Ativação da task (taskIsActive) | Inicia como ativa por padrão, desativada quando concluida
    *
    * 10 - Permissão para compartilhar com os supporters (taskSharedWithSupporters) |
    *      Inicia falso por privacidade, mudando pra true caso o usuário desejar compartilhar
    *      com alguem
    *
    *
    * Ao final, o construtor também cria um novo TaskRecordModel, recebendo como valores:
    *
    * 11 - Status da Tarefa (taskStatus) | Recebe como valor o status PENDING
    * 12 - Data de conclusão efetiva da Tarefa (conclusionDate) | Recebe null como valor padrão, sendo alterado somente na conclusão da tarefa
    * 13 - Data de conclusão estimada da Tarefa (ScheduledDate) | Recebe como valor padrão o dia seguinte
    * 14 - Data de ínicio da tarefa (StartDate) | Conforme definido no item 4
    * 15 - Data de fim efetivo da Tar
    *
    * */
    public TaskModel(
            @NonNull UserPerformerModel userPerformer,
            @NonNull String taskTitle,
            String taskDescription,
            LocalDateTime startDate
            ) {
        this.userPerformer = userPerformer;
        changeTaskTitle(taskTitle);

        if (taskDescription != null) {
            changeTaskDescription(taskDescription);
        }

        if(startDate == null){
            startDate = LocalDateTime.now();
        }

        this.taskId = new TaskId();
        this.weeklyTaskFrequency = Set.of();
        this.taskFrequency = TaskFrequency.ONETIME;
        this.taskCreatedAt = LocalDateTime.now();
        this.taskIsActive = true;
        this.taskSharedWithSupporters = false;

        createRecord(
                TaskStatus.PENDING,
                startDate.plusDays(1),
                null,
                startDate,
                null
        );

    }
    /*Getter da descrição, dado que está pode ser null
    * Para demais atributos padronizados foi usado os Getters do lombok
    * */
    public Optional<String> getTaskDescription() {
        return Optional.ofNullable(taskDescription);
    }

    public LocalDateTime getRecordCompletedAt(){
        return taskRecords.getLast().taskCompletedAt();
    }

    /*
    * Getters de TaskRecodModel
    * o TaskRecordModel é um mero registro das alterçaões da Task, para o usuário final,
    * os atributos são da própria task, cada alteração na Task gera um novo TaskRecordModel,
    * entretanto, como os valores relevantes para as operações são do estado ATUAL da task,
    * os getters pegam o atributo do último TaskRecordModel disponível, e os setters criam
    * um novo TaskRecordModel para registrar a alteração.
    */
    public List<TaskRecordModel> getTaskRecords() {
        return List.copyOf(taskRecords);
    }

   public LocalDateTime getRecordUpdatedAt(){
        return taskRecords.getLast().recordCreatedAt();
   }

    public LocalDateTime getRecordScheduledDate(){
        return taskRecords.getLast().recordScheduledDate();
    }

    public TaskStatus getTaskStatus() {
        return taskRecords.getLast().taskStatus();
    }

    public LocalDateTime getStartDate(){
       return taskRecords.getLast().taskStartDate();
    }

    public LocalDateTime getEndDate(){
        return taskRecords.getLast().taskEndDate();
    }

    public LocalDateTime getTaskCompletedAt(){
       return taskRecords.getLast().taskCompletedAt();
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


    /*
    *
    * Setters do TaskRecordModel (Muito mais "alteradores" do que setters)
    *
    * */
    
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
                taskRecords.getLast().taskCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                taskRecords.getLast().taskEndDate()
        );
    }

    public TaskRecordModel changeStartDate(LocalDateTime startDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().taskCompletedAt(),
                startDate,
                taskRecords.getLast().taskEndDate()
                );
    }

    public TaskRecordModel changeEndDate(LocalDateTime endDate){

        return createRecord(
                getTaskStatus(),
                taskRecords.getLast().recordScheduledDate(),
                taskRecords.getLast().taskCompletedAt(),
                taskRecords.getLast().taskStartDate(),
                endDate
        );
    }

    public boolean isActive(){
       return this.taskIsActive;
    }

    public void changeTaskTitle(@NonNull String newTitle){

        newTitle = newTitle.strip();

        if (newTitle.isBlank()){
            throw new IllegalArgumentException(
                    "Task title cannot be blank."
            );
        }

        if (newTitle.length() > MAX_TITLE_LENGTH) {
            throw new IllegalArgumentException(
                    "Task title cannot exceed 100 characters."
            );
        }

        this.taskTitle = newTitle;
    }
    /*
    * o metodo changeTaskDescription deve ser chamado unicamente quando uma descrição
    * vier a ser inserida, por isso possui validações contra entradas null ou em branco.
    * */
    public void changeTaskDescription(@NonNull String newDescription){

        newDescription = newDescription.strip();

        if (newDescription.isBlank()){
            throw new IllegalArgumentException(
                    "Task description cannot be blank."
            );
        }

        if (newDescription.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException(
                    "Task description cannot exceed 800 characters."
            );
        }

        this.taskDescription = newDescription;
    }

    public void removeDescription(){
        this.taskDescription = null;
    }

    public void activateTask(){
        this.taskIsActive = true;
    }

    public void deactivateTask(){
        this.taskIsActive = false;
    }

    public void shareWithSupporters(){
        this.taskSharedWithSupporters = true;
    }

    public void makePrivate(){
        this.taskSharedWithSupporters = false;
    }

    public void changeFrequency(TaskFrequency newFrequency){
        this.taskFrequency = newFrequency;
    }

}
