package io.github.vitorhgomesl.tomichi.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserSupporter extends User{
    private UserPerformer[] userPerformers;

    public UserSupporter(
            UUID id,
            String username,
            String email) {
        super(id, username, email);
        }
}
