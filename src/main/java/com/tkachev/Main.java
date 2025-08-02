package com.tkachev;

import com.tkachev.config.ApplicationConfig;
import com.tkachev.controllers.ApplicationController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        ApplicationController applicationController = context.getBean("applicationController", ApplicationController.class);
        Thread consoleListenerThread = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("""
                        Please enter one of operation type:
                        -ACCOUNT_CREATE
                        -SHOW_ALL_USERS
                        -ACCOUNT_CLOSE
                        -ACCOUNT_WITHDRAW
                        -ACCOUNT_DEPOSIT
                        -ACCOUNT_TRANSFER
                        -USER_CREATE
                        -EXIT
                        """);
                String operation = scanner.nextLine();
                if (operation.equals("EXIT")) {
                    System.out.println("Bye!");
                    break;
                }
                System.out.println(applicationController.control(operation, scanner));
            }
            scanner.close();
        });
        consoleListenerThread.start();
    }
}