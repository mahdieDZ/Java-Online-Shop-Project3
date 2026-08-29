package ir.ac.kntu;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Wallet {

    public void manageWallet(User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println("Your wallet balance: " + user.getWallet());
        System.out.println("1. Charge   2. Transactions");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                charge(user);
                break;
            case "2":
                transactions(user);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void charge(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println("How much do you want to add?");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        user.setWallet(user.getWallet() + amount);


        //  Transaction tr = new Transaction("Charge", amount, LocalDateTime.now());
        //user.addTransaction(tr);
    }

    private void transactions(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println("Filter based on time? (y/n)");
        String answer = scanner.nextLine();
        if ("n".equalsIgnoreCase(answer)) {
            showTransactions(user);
        } else {
            showBasedOnTime(user);
        }
    }

    private void showTransactions(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        int index = 0;
        if(user.getTransactionList() == null){
            System.out.println("empty");
            return;
        }
        for (Transaction tr : user.getTransactionList()) {
            System.out.println(index + " -- " + tr);
            index++;
        }

        System.out.println("Which one?");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice >= 0 && choice < user.getTransactionList().size()) {
            Transaction transaction = user.getTransactionList().get(choice);
            System.out.println(transaction);
        } else {
            System.out.println("Invalid index.");
        }
    }

    private void showBasedOnTime(User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try {
            System.out.print("Enter start date and time (yyyy-MM-dd HH:mm): ");
            String startStr = scanner.nextLine();
            LocalDateTime start = LocalDateTime.parse(startStr, formatter);

            System.out.print("Enter end date and time (yyyy-MM-dd HH:mm): ");
            String endStr = scanner.nextLine();
            LocalDateTime end = LocalDateTime.parse(endStr, formatter);

            boolean found = false;
            for (Transaction tr : user.getTransactionList()) {
                LocalDateTime time = tr.getTimestamp(); // فرض بر این است که Transaction زمان دارد
                if (time.isAfter(start) && time.isBefore(end)) {
                    System.out.println(tr);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No transactions found in this time range.");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid format! Please use yyyy-MM-dd HH:mm");
        }
    }
}
