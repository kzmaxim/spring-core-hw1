package com.tkachev.repository;

import com.tkachev.models.Account;
import com.tkachev.models.User;
import com.tkachev.util.Database;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public List<Account> findByUser(User user) {
        return Database.getAccountList().stream()
                .filter(a -> Objects.equals(a.getUserId(), user.getId()))
                .collect(Collectors.toList());
    }

}
