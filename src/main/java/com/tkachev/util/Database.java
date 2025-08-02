package com.tkachev.util;

import com.tkachev.models.Account;
import com.tkachev.models.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Database {
    private static final List<User> userList = new ArrayList<>();
    private static final List<Account> accountList = new ArrayList<>();

    public static List<User> getUserList() {
        return userList;
    }

    public static List<Account> getAccountList() {
        return accountList;
    }
}
