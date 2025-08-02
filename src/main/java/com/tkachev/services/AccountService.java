package com.tkachev.services;

import com.tkachev.errors.*;
import com.tkachev.models.Account;
import com.tkachev.models.User;
import com.tkachev.repository.AccountRepository;
import com.tkachev.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Value("${account.transfer-commission}")
    private double commission;

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Value("${account.default-amount}")
    private Double defaultAmount;

    @Autowired
    public AccountService(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public List<Account> getByUserId(long userId) {
        Optional<User> userOptional = userRepository.getUser(userId);
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException();
        }
        User user = userOptional.get();
        return accountRepository.findByUser(user);
    }

    public Account createAccount(long userId) {
        Optional<User> user = userRepository.getUser(userId);
        if (user.isEmpty()) {
            throw new AccountNotFoundException();
        }
        Account account = new Account(userId, defaultAmount);
        user.get().getAccountList().add(account);
        accountRepository.createAccount(account);
        return account;
    }

    public void closeAccount(long id) {
        Optional<Account> accountOptional = accountRepository.getAccount(id);
        if (accountOptional.isEmpty()) {
            throw new AccountNotFoundException();
        }
        Optional<User> userOptional = userRepository.getUser(accountOptional.get().getUserId());
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException();
        }
        User user = userOptional.get();
        Account account = accountOptional.get();
        user.getAccountList().getFirst().setMoneyAmount(user.getAccountList().getFirst().getMoneyAmount() + account.getMoneyAmount());
        user.getAccountList().remove(account);
        accountRepository.deleteAccount(account);
    }

    public void depositAccount(long id, double amount) {
        if (amount < 0) {
            throw new AmountException("Amount cannot be negative");
        }
        Optional<Account> accountOptional = accountRepository.getAccount(id);
        if (accountOptional.isEmpty()) {
            throw new AccountNotFoundException();
        }
        accountOptional.get().setMoneyAmount(accountOptional.get().getMoneyAmount() + amount);
    }


    public void transferAccount(long fromId, long toId, double amount) {
        if (amount < 0) {
            throw new AmountException("Amount cannot be negative");
        }
        Optional<Account> fromOptional = accountRepository.getAccount(fromId);
        Optional<Account> toOptional = accountRepository.getAccount(toId);
        if (fromOptional.isEmpty() || toOptional.isEmpty()) {
            throw new AccountNotFoundException();
        }
        Account from = fromOptional.get();
        Account to = toOptional.get();
        if (from.getMoneyAmount() < (amount + amount*commission)) {
            throw new AmountException(from.getMoneyAmount()-(amount + amount*commission));
        }
        to.setMoneyAmount(to.getMoneyAmount() + amount);
        from.setMoneyAmount(from.getMoneyAmount() - (amount + amount*commission));
    }

    public void withdrawAccount(long id, double amount) {
        if (amount < 0) {
            throw new AmountException("Amount cannot be negative");
        }
        Optional<Account> accountOptional = accountRepository.getAccount(id);
        if (accountOptional.isEmpty()) {
            throw new AccountNotFoundException();
        }
        Account account = accountOptional.get();
        if (account.getMoneyAmount() < amount) {
            throw new AmountException(account.getMoneyAmount()-amount);
        }
        account.setMoneyAmount(account.getMoneyAmount() - amount);
    }


}
