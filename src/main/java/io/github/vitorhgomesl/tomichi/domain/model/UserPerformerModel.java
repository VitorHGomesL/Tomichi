package io.github.vitorhgomesl.tomichi.domain.model;

import java.util.Arrays;
import java.util.UUID;

public class UserPerformerModel extends UserModel {
    private UserSupporterModel[] userSupporters;

    public UserPerformerModel(
            UUID id,
            String username,
            String email) {
        super(id, username, email);
    }

    @Override
    public String toString() {
        return super.toString() +
                "userSupporters=" + Arrays.toString(userSupporters) +
                '}';
    }
}

