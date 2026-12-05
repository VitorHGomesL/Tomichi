package io.github.vitorhgomesl.tomichi.domain.model;

import java.util.UUID;

public class UserSupporterModel extends UserModel {
    private UserPerformerModel[] userPerformers;

    public UserSupporterModel(
            UUID id,
            String username,
            String email) {
        super(id, username, email);
        }
}
