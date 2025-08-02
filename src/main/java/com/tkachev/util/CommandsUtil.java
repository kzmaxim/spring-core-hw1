package com.tkachev.util;

import java.util.List;

public class CommandsUtil {
    private static List<String> commands = List.of(
            "USER_CREATE",
            "SHOW_ALL_USERS",
            "ACCOUNT_CREATE",
            "ACCOUNT_CLOSE",
            "ACCOUNT_DEPOSIT",
            "ACCOUNT_TRANSFER",
            "ACCOUNT_WITHDRAW"
    );

    public static List<String> getCommands() {
        return commands;
    }
}
