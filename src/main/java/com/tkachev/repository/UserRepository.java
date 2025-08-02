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

    public void createUser(User user, Account account) {
        Database.getUserList().add(user);
        Database.getAccountList().add(account);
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
