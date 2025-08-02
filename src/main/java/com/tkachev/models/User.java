package com.tkachev.models;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


public class User {
    private static Long currentUserId = 0L;
    private Long id;
    private String login;
    private List<Account> accountList;

    public User() {
        this.id = currentUserId;
        this.accountList = new ArrayList<>();
    }

    public User(String login) {
        this.login = login;
        this.id = ++currentUserId;
        this.accountList = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList(List<Account> accountList) {
        this.accountList = accountList;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                '}';
    }
}
