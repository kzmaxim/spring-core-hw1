package com.tkachev.controllers;

import com.tkachev.errors.UserAlreadyExistsException;
import com.tkachev.errors.UserNotFoundException;
import com.tkachev.models.User;
import com.tkachev.services.AccountService;
import com.tkachev.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class UserController {
    private final UserService userService;
    private final AccountService accountService;

    @Autowired
    public UserController(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public String createUser() {
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter login for new user:");
            String login = scanner.nextLine();
            User user = userService.save(login);
            return "User created: " + user + "\n /accountList=" + accountService.getByUserId(user.getId());
        } catch (UserAlreadyExistsException | UserNotFoundException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "User not created: " + e.getMessage();
        }
    }

    public String showUsers() {
        List<User> all = userService.findAll();
        if (all.isEmpty()) {
            return "List is empty";
        }
        return "List of users: " + all;
    }


}
