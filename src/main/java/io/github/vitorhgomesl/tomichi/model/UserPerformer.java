package io.github.vitorhgomesl.tomichi.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserPerformer extends User{
    private UserSupporter[] userSupporters;

    public UserPerformer(
            UUID id,
            String username,
            String email) {
        super(id, username, email);
    }
}

