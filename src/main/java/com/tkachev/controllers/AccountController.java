package com.tkachev.controllers;

import com.tkachev.errors.AccountAlreadyExistsException;
import com.tkachev.errors.AccountNotFoundException;
import com.tkachev.errors.AmountException;
import com.tkachev.errors.UserNotFoundException;
import com.tkachev.models.Account;
import com.tkachev.services.AccountService;
import com.tkachev.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountController {
    private final UserService userService;
    private final AccountService accountService;

    @Autowired
    public AccountController(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public String createAccount(Scanner scanner) {
        try {
            System.out.println("Enter the user id for which to create an account:");
            long id = scanner.nextLong();
            scanner.nextLine();
            Account account = accountService.createAccount(id);
            return "New account created with id: " + account.getId() + " for user: " + userService.findById(account.getUserId());
        } catch (AccountNotFoundException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not created: " + e.getMessage();
        }
    }

    public String closeAccount(Scanner scanner) {
        try {
            System.out.println("Enter account ID to close:");
            long id = scanner.nextLong();
            scanner.nextLine();
            accountService.closeAccount(id);
            return "Account with id " + id + " closed";
        } catch (UserNotFoundException | AccountNotFoundException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not closed: " + e.getMessage();
        }
    }

    public String withdrawAccount(Scanner scanner) {
        try {
            System.out.println("Enter account ID to withdraw from:");
            long id = scanner.nextLong();
            scanner.nextLine();
            System.out.println("Enter amount to withdraw:");
            long amount = scanner.nextLong();
            scanner.nextLine();
            accountService.withdrawAccount(id, amount);
            return "Account with id " + id + " withdrawed successfully";
        } catch (AccountAlreadyExistsException | AmountException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not withdrawn: " + e.getMessage();
        }
    }

    public String depositAccount(Scanner scanner) {
        try {
            System.out.println("Enter account ID:");
            long id = scanner.nextLong();
            scanner.nextLine();
            System.out.println("Enter amount to deposit:");
            long amount = scanner.nextLong();
            scanner.nextLine();
            accountService.depositAccount(id, amount);
            return "Account with id " + id + " deposited on amount " + amount + " successfully";
        } catch (AccountNotFoundException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Error with deposit account: " + e.getMessage();
        }
    }
    public String transferAccount(Scanner scanner) {
        try {
            System.out.println("Enter source account ID:");
            long fromId = scanner.nextLong();
            scanner.nextLine();
            System.out.println("Enter target account ID:");
            long toId = scanner.nextLong();
            scanner.nextLine();
            System.out.println("Enter amount to transfer:");
            long amount = scanner.nextLong();
            scanner.nextLine();
            accountService.transferAccount(fromId, toId, amount);
            return "Amount " + amount + " transferred from account ID " + fromId + " to account ID " + toId;
        } catch (AccountNotFoundException | AmountException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Error with transfer: " + e.getMessage();
        }
    }
}
