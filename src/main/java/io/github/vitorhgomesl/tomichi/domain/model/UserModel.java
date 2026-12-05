package io.github.vitorhgomesl.tomichi.domain.model;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

public abstract class UserModel {
    private final UUID id;
    private String username;
    private final LocalDateTime createdAt;
    private String email;
    private boolean active;

    public UserModel(UUID id, String username, String email) {
        this.id = id;
        this.username = username.trim().toLowerCase(Locale.ROOT);
        this.createdAt = LocalDateTime.now();
        this.email = email.trim().toLowerCase(Locale.ROOT);
        this.active = false;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void setUsername(String username) {
        this.username = username.trim().toLowerCase(Locale.ROOT);
    }

    public void setEmail(String email) {
        this.email = email.trim().toLowerCase(Locale.ROOT);
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "UserModel{" +
                "id=" + id +
                ", \nusername='" + username + '\'' +
                ", \ncreatedAt=" + createdAt +
                ", \nemail='" + email + '\'' +
                ", \nactive=" + active +
                '}';
    }
}
