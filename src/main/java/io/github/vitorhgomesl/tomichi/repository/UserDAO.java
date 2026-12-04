package io.github.vitorhgomesl.tomichi.repository;

import io.github.vitorhgomesl.tomichi.exception.UserNotFoundException;
import io.github.vitorhgomesl.tomichi.model.UserPerformerModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserDAO {
    private List<UserPerformerModel> userPerformerList= new ArrayList<>();

    public UserPerformerModel save(final UserPerformerModel userPerformer){
        userPerformerList.add(userPerformer);
        return userPerformer;
    }

    public UserPerformerModel update(final String username, UserPerformerModel userPerformerModel){
        UserPerformerModel foundUser = findByUserName(username);

        foundUser.setUsername(userPerformerModel.getUsername());
        foundUser.setEmail(userPerformerModel.getEmail());

        return foundUser;
    }

    public void delete(final String username){
        UserPerformerModel foundUser = findByUserName(username);

        userPerformerList.remove(foundUser);

    }

    public UserPerformerModel findByUserName(String username){
        return userPerformerList.stream()
                .filter(u -> u.getUsername().equals(username.toLowerCase()))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("There is no users with that username"));
    }

    public List<UserPerformerModel> showAll(){
        return userPerformerList;
    }
}
