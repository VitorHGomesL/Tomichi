package io.github.vitorhgomesl.tomichi.model;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class User {
    private final UUID id;
    private String username;
    private final LocalDateTime createdAt;
    private String email;
    private boolean active;

    public User(UUID id, String username, String email) {
        this.id = id;
        this.username = username;
        this.createdAt = LocalDateTime.now();
        this.email = email;
        this.active = false;
    }
}
