package service;

import lombok.extern.slf4j.Slf4j;
import models.User;

import java.util.List;
import java.util.Optional;

@Slf4j
public class UserService {

    public List<User> filterUsersOver30(List<User> users){
        if(users == null){
            throw new IllegalArgumentException("The users list is null");
        }

        log.info("Filtering users over 30");
        return users.stream()
                .filter(user -> user.getAge() > 30)
                .toList();
    }

    public Optional<User> findUserById(List<User> users, int id){
        if(users == null){
            throw new IllegalArgumentException("The users list is null");
        }
        if(id <= 0){
            throw new IllegalArgumentException("The id number must be positive");
        }
        log.info("Starting filtering user by id");
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }
}
