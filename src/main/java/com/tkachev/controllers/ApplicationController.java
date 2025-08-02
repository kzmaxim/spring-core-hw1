package com.tkachev.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ApplicationController {
    private final AccountController accountController;
    private final UserController userController;

    @Autowired
    public ApplicationController(AccountController accountController, UserController userController) {
        this.accountController = accountController;
        this.userController = userController;
    }


    public String control(String command) {
        switch (command) {
            case "USER_CREATE": userController.createUser();
            case "SHOW_ALL_USERS": userController.showUsers();
            case "ACCOUNT_CREATE": accountController.createAccount();
            case "ACCOUNT_CLOSE": accountController.closeAccount();
            case "ACCOUNT_DEPOSIT": accountController.depositAccount();
            case "ACCOUNT_TRANSFER": accountController.transferAccount();
            case "ACCOUNT_WITHDRAW": accountController.withdrawAccount();
            default: return "Invalid command: " + command;
        }
    }

}
