package com.tkachev.repository;

import com.tkachev.models.Account;
import com.tkachev.models.User;
import com.tkachev.util.Database;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {
    public UserRepository() {
    }

    public void createUser(User user) {
        Database.getUserList().add(user);
    }
    public List<User> getUsers() {
        return Database.getUserList();
    }
    public Optional<User> getUser(long id) {
        return Database.getUserList().stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }
}
