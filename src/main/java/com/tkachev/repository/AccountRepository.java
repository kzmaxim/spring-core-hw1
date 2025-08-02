package com.tkachev.repository;

import com.tkachev.models.Account;
import com.tkachev.util.Database;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AccountRepository {

    public AccountRepository() {}

    public void createAccount(Account account) {
        Database.getAccountList().add(account);
    }

    public Optional<Account> getAccount(Long id) {
        return Database.getAccountList().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public void deleteAccount(Account account) {
        Database.getAccountList().remove(account);
    }

}
