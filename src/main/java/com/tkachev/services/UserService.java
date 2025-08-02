package com.tkachev.services;

import com.tkachev.errors.UserAlreadyExistsException;
import com.tkachev.models.Account;
import com.tkachev.models.User;
import com.tkachev.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Value("${account.default-amount}")
    private Double defaultAmount;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findById(long id) {
        return userRepository.getUser(id);
    }

    public User save(String login) {
        if (checkUser(login)) {
            throw new UserAlreadyExistsException();
        }
        User user = new User(login);
        Account account = new Account(user.getId(), defaultAmount);
        account.setUserId(user.getId());
        user.getAccountList().add(account);
        userRepository.createUser(user, account);
        return user;
    }

    public List<User> findAll() {
        return userRepository.getUsers();
    }

    private boolean checkUser(String login) {
        List<User> users = userRepository.getUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getLogin().equals(login)) {
                found = true;
                break;
            }
        }
        return found;
    }
}
