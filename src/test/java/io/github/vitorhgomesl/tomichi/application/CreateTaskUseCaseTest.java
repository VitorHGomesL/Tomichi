package io.github.vitorhgomesl.tomichi.application;

import io.github.vitorhgomesl.tomichi.application.dto.TaskOutput;
import io.github.vitorhgomesl.tomichi.application.input.CreateTaskInput;
import io.github.vitorhgomesl.tomichi.domain.TaskRepository;
import io.github.vitorhgomesl.tomichi.domain.model.TaskModel;
import io.github.vitorhgomesl.tomichi.domain.model.UserPerformerModel;
import io.github.vitorhgomesl.tomichi.infrastructure.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {
    @Mock
    TaskRepository repository;

    @InjectMocks
    CreateTaskUseCase useCase;

    UserPerformerModel userPerformer;

    @BeforeEach
    void setUp(){

        userPerformer = new UserPerformerModel(
                UUID.randomUUID(),
                "Lucas",
                "lucas@email.com"
        );
    }


    @Test
    void shoudCreateTaskSuccessfully(){
        //given

        var input = new CreateTaskInput(
                userPerformer,
                "Estudar java",
                "Finalizar o módulo de Records",
                null);

        when(repository.save(any(TaskModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));


        //when

        TaskOutput output = useCase.execute(input);

        //then

        assertNotNull(output);
        assertNotNull(output.taskId());
        assertEquals("Estudar java", output.taskTitle());
        assertEquals(Optional.of("Finalizar o módulo de Records"), output.taskDescription());

        verify(repository, times(1)).save(any(TaskModel.class));

    }
}