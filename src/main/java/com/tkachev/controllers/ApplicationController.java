package com.tkachev.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;


@Component
public class ApplicationController {
    private final AccountController accountController;
    private final UserController userController;

    @Autowired
    public ApplicationController(AccountController accountController, UserController userController) {
        this.accountController = accountController;
        this.userController = userController;
    }


    public String control(String command, Scanner scanner) {
        String response = null;
        switch (command) {
            case "USER_CREATE": response = userController.createUser(scanner); break;
            case "SHOW_ALL_USERS": response = userController.showUsers(scanner); break;
            case "ACCOUNT_CREATE": response = accountController.createAccount(scanner); break;
            case "ACCOUNT_CLOSE": response = accountController.closeAccount(scanner); break;
            case "ACCOUNT_DEPOSIT": response = accountController.depositAccount(scanner); break;
            case "ACCOUNT_TRANSFER": response = accountController.transferAccount(scanner); break;
            case "ACCOUNT_WITHDRAW": response = accountController.withdrawAccount(scanner); break;
            default: response = "Invalid command: " + command;
        }
        return response;
    }

}
