package ir.ac.kntu;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Admin {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";

    private String username;
    private String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void showMenu(List<Transaction> transaction, List<Request> allRequest) {
        Scanner scanner = ScannerWrapper.getScanner();

        while (true) {
            System.out.println(BLUE + "\nAdmin Menu:" + RESET);
            System.out.println(BLUE + "1/Authentication" + RESET);
            System.out.println(BLUE + "2/Requests" + RESET);
            System.out.println(BLUE + "3/Orders" + RESET);
            System.out.println(RED + "4/Exit" + RESET);

            String command = scanner.nextLine();
            switch (command) {
                case "1":
                    authentication();
                    break;
                case "2":
                    handleRequests(/*allRequest*/);
                    break;
                case "3":
                    handleOrders(transaction);
                    break;
                case "4":
                    System.out.println(RED + "Exiting admin menu." + RESET);
                    return;
                default:
                    System.out.println(RED + "Invalid choice. Try again." + RESET);
            }
        }
    }

    private void handleRequests() {
        List<Request> requests = fetchAllRequests();
        if (requests.isEmpty()) {
            return;
        }

        requests = promptForFiltering(requests);
        displayRequests(requests);

        int choice = selectRequest(requests);
        if (choice == -1) {
            return;
        }

        Request selected = requests.get(choice);
        respondToRequest(selected);
    }

    private List<Request> fetchAllRequests() {
        FirstMenu main = new FirstMenu();
        List<Request> list = main.getAllRequest();

        if (list.isEmpty()) {
            System.out.println(RED + "No requests available." + RESET);
        }
        return list;
    }

    private List<Request> promptForFiltering(List<Request> list) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "Filter requests? (y/n)" + RESET);
        String input = scanner.nextLine();

        return "y".equalsIgnoreCase(input) ? filterRequests(list) : list;
    }

    private void displayRequests(List<Request> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " // " + list.get(i));
        }
    }

    private int selectRequest(List<Request> list) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "Which request to respond?" + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 0 || choice >= list.size()) {
            System.out.println(RED + "Invalid choice." + RESET);
            return -1;
        }

        return choice;
    }

    private void respondToRequest(Request request) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(request);
        System.out.println(BLUE + "Write your response:" + RESET);
        String response = scanner.nextLine();
        request.setSupportResponse(response);

        System.out.println(BLUE + "Set status: 1.REGISTERED  2.IN_PROGRESS  3.CLOSED" + RESET);
        String status = scanner.nextLine();
        switchCaseHandleRequest(status, request);
    }

    private void switchCaseHandleRequest(String statusChoice, Request selectedRequest) {
        switch (statusChoice) {
            case "1":
                selectedRequest.setStatus(RequestStatus.REGISTERED);
                break;
            case "2":
                selectedRequest.setStatus(RequestStatus.IN_PROGRESS);
                break;
            case "3":
                selectedRequest.setStatus(RequestStatus.CLOSED);
                break;
            default:
                System.out.println(RED + "Invalid status choice." + RESET);
        }
    }

    private List<Request> filterRequests(List<Request> requests) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "Filter based on:" + RESET);
        System.out.println(BLUE + "1. Status" + RESET);
        System.out.println(BLUE + "2. Type" + RESET);

        String command = scanner.nextLine();
        return switchCaseFilterRequests(command, requests);
    }

    private List<Request> switchCaseFilterRequests(String command, List<Request> requests) {
        List<Request> filtered = new ArrayList<>();
        Scanner scanner = ScannerWrapper.getScanner();

        switch (command) {
            case "1":
                filtered = firstCommand(requests);
                break;

            case "2":
                filtered = secondCommand(requests);
                break;
            default:
                System.out.println(RED + "Invalid filter choice." + RESET);
        }
        return filtered;
    }

    private List<Request> firstCommand(List<Request> requests) {
        List<Request> filtered = new ArrayList<>();
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println(BLUE + "Choose status:" + RESET);
        System.out.println(BLUE + "1.REGISTERED" + RESET);
        System.out.println(BLUE + "2.IN_PROGRESS" + RESET);
        System.out.println(BLUE + "3.CLOSED" + RESET);
        String statusInput = scanner.nextLine();
        String statusFilter = null;
        switch (statusInput) {
            case "1" -> statusFilter = "REGISTERED";
            case "2" -> statusFilter = "IN_PROGRESS";
            case "3" -> statusFilter = "CLOSED";
            default -> {
                return null;
            }
        }
        if (statusFilter == null) {
            System.out.println(RED + "Invalid status choice." + RESET);
            return requests;
        }
        for (Request r : requests) {
            if (r.getRequestStatus().name().equalsIgnoreCase(statusFilter)) {
                filtered.add(r);
            }
        }
        return filtered;
    }

    private List<Request> secondCommand(List<Request> requests) {
        List<Request> filtered = new ArrayList<>();
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println(BLUE + "Choose type:" + RESET);
        System.out.println(BLUE + "1.PRODUCT_QUALITY" + RESET);
        System.out.println(BLUE + "2.ORDER_DISCREPANCY" + RESET);
        System.out.println(BLUE + "3.SETTINGS_ISSUE" + RESET);
        System.out.println(BLUE + "4.ORDER_NOT_RECEIVED" + RESET);
        String typeInput = scanner.nextLine();
        String typeFilter = null;
        switch (typeInput) {
            case "1" -> typeFilter = "PRODUCT_QUALITY";
            case "2" -> typeFilter = "ORDER_DISCREPANCY";
            case "3" -> typeFilter = "SETTINGS_ISSUE";
            case "4" -> typeFilter = "ORDER_NOT_RECEIVED";
            default -> {
                return null;
            }
        }
        for (Request r : requests) {
            if (r.getRequestType().name().equalsIgnoreCase(typeFilter)) {
                filtered.add(r);
            }
        }
        return filtered;

    }

    private void handleOrders(List<Transaction> transactions) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "Filter based on:" + RESET);
        System.out.println(BLUE + "1. Buyer" + RESET);
        System.out.println(BLUE + "2. Time" + RESET);
        System.out.println(BLUE + "3. No filter (show all)" + RESET);
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                filterByBuyer(transactions);
                break;
            case "2":
                filterByTime(transactions);
                break;
            case "3":
                showAllTransactions(transactions);
                break;
            default:
                System.out.println(RED + "Invalid choice." + RESET);
        }
    }

    private void filterByBuyer(List<Transaction> transactions) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "Buyer email?" + RESET);
        String email = scanner.nextLine();

        boolean found = false;
        for (Transaction t : transactions) {
            if (t.getEmail().equalsIgnoreCase(email)) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) {
            System.out.println(RED + "No transactions found for this email." + RESET);
        }
    }

    private void filterByTime(List<Transaction> transactions) {
        Scanner scanner = ScannerWrapper.getScanner();

        try {
            System.out.println(BLUE + "Enter start date (yyyy-MM-dd):" + RESET);
            LocalDate startDate = LocalDate.parse(scanner.nextLine());

            System.out.println(BLUE + "Enter end date (yyyy-MM-dd):" + RESET);
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            boolean found = false;
            for (Transaction t : transactions) {
                LocalDate txDate = t.getDate();
                if ((txDate.isEqual(startDate) || txDate.isAfter(startDate)) &&
                    (txDate.isEqual(endDate) || txDate.isBefore(endDate))) {
                    System.out.println(t);
                    found = true;
                }
            }
            if (!found) {
                System.out.println(RED + "No transactions found in this date range." + RESET);
            }

        } catch (DateTimeParseException e) {
            System.out.println(RED + "Invalid date format. Please use yyyy-MM-dd." + RESET);
        }
    }

    private void showAllTransactions(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            System.out.println(RED + "No transactions available." + RESET);
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    private void authentication() {
        Scanner scanner = ScannerWrapper.getScanner();
        FirstMenu main = new FirstMenu();
        List<Seller> pending = main.getSellerList();

        if (pending.isEmpty()) {
            System.out.println(RED + "No pending sellers." + RESET);
            return;
        }

        showSellers(pending);

        int choice = getSellerChoice(scanner, pending.size());
        if (choice == -1) {
            return;
        }

        Seller selected = pending.get(choice);
        System.out.println(selected);

        reviewSeller(scanner, selected);

        pending.set(choice, selected);
        main.setSellerList(pending);
    }

    private void showSellers(List<Seller> sellers) {
        for (int i = 0; i < sellers.size(); i++) {
            System.out.println(i + " // " + sellers.get(i));
        }
    }

    private int getSellerChoice(Scanner scanner, int size) {
        System.out.println(BLUE + "Which seller to review?" + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 0 || choice >= size) {
            System.out.println(RED + "Invalid choice." + RESET);
            return -1;
        }
        return choice;
    }

    private void reviewSeller(Scanner scanner, Seller seller) {
        System.out.println(GREEN + "Accept seller? (y/n)" + RESET);
        String command = scanner.nextLine();

        if ("y".equalsIgnoreCase(command)) {
            seller.setAccepted(true);
            System.out.println(GREEN + "Seller accepted." + RESET);
        } else {
            System.out.println(BLUE + "Enter reason for rejection:" + RESET);
            String reason = scanner.nextLine();
            seller.setReason(reason);
            System.out.println("Seller rejected with reason: " + reason);
        }
    }

}
