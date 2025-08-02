package com.tkachev.controllers;

import com.tkachev.errors.AccountAlreadyExistsException;
import com.tkachev.errors.AmountException;
import com.tkachev.errors.UserAlreadyExistsException;
import com.tkachev.models.Account;
import com.tkachev.models.User;
import com.tkachev.services.AccountService;
import com.tkachev.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ApplicationController {
    private final UserService userService;
    private final AccountService accountService;
    private final String success = "success";

    @Autowired
    public ApplicationController(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public String createUser() {
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter login for new user:");
            String login = scanner.nextLine();
            return "User created: " + userService.save(login);
        } catch (UserAlreadyExistsException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "User not created: " + e.getMessage();
        }
    }

    public String createAccount() {
        try(Scanner scanner = new Scanner(System.in)) {
            long id = scanner.nextLong();
            Account account = accountService.createAccount(id);
            return "New account created with id: " + account.getId() + " for user: " + userService.findById(account.getUserId());
        } catch (AccountAlreadyExistsException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not created: " + e.getMessage();
        }
    }

    public String showUsers() {
        List<User> all = userService.findAll();
        if (all.isEmpty()) {
            return "List is empty";
        }
        return "List of users: " + all;
    }

    public String closeAccount() {
        try(Scanner scanner = new Scanner(System.in)) {
            long id = scanner.nextLong();
            accountService.closeAccount(id);
            return "Account with id " + id + " closed";
        } catch (UserAlreadyExistsException | AccountAlreadyExistsException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not closed: " + e.getMessage();
        }
    }

    public String withdrawAccount() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter account ID to withdraw from:");
            long id = scanner.nextLong();
            System.out.println("Enter amount to withdraw:");
            long amount = scanner.nextLong();
            accountService.withdrawAccount(id, amount);
            return "Account with id " + id + " withdrawed successfully";
        } catch (AccountAlreadyExistsException | AmountException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Account not withdrawn: " + e.getMessage();
        }
    }

    public String depositAccount() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter account ID:");
            long id = scanner.nextLong();
            System.out.println("Enter amount to deposit:");
            long amount = scanner.nextLong();
            accountService.depositAccount(id, amount);
            return "Account with id " + id + " deposited on amount " + amount + " successfully";
        } catch (AccountAlreadyExistsException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Error with deposit account: " + e.getMessage();
        }
    }
    public String transferAccount() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter source account ID:");
            long fromId = scanner.nextLong();
            System.out.println("Enter target account ID:");
            long toId = scanner.nextLong();
            System.out.println("Enter amount to transfer:");
            long amount = scanner.nextLong();
            accountService.transferAccount(fromId, toId, amount);
            return "Amount " + amount + " transferred from account ID " + fromId + " to account ID " + toId;
        } catch (AccountAlreadyExistsException | AmountException e) {
            return e.getMessage();
        } catch (Exception e) {
            return "Error with transfer: " + e.getMessage();
        }
    }
}
