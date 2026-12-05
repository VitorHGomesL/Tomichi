package io.github.vitorhgomesl.tomichi.service;

import java.util.UUID;
import org.springframework.util.Assert;


public record TaskId(UUID id) {
    public TaskId{
        Assert.notNull(id, "Id must not be null");
    }

    public TaskId(){
        this(UUID.randomUUID());
    }
}
