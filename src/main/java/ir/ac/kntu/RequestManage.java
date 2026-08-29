package ir.ac.kntu;

import java.util.Scanner;
import java.util.List;

public class RequestManage {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";

    public void requestMenu(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE + "1.add request  2.see requests" + RESET);
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                userRequest(user);
                break;
            case "2":
                seeRequest(user);
                break;
            default:
                return;
        }
    }

    public void userRequest(User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        RequestType requestType = getRequestType(scanner);
        if (requestType == null) {
            return;
        }

        String requestText = getRequestText(scanner);

        registerRequest(user, requestType, requestText);
    }

    private RequestType getRequestType(Scanner scanner) {
        System.out.println(BLUE + "RequestType:" + RESET);
        System.out.println(BLUE + "1. PRODUCT_QUALITY" + RESET);
        System.out.println(BLUE + "2. ORDER_DISCREPANCY" + RESET);
        System.out.println(BLUE + "3. SETTINGS_ISSUE" + RESET);
        System.out.println(BLUE + "4. ORDER_NOT_RECEIVED" + RESET);

        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                return RequestType.PRODUCT_QUALITY;
            case "2":
                return RequestType.ORDER_DISCREPANCY;
            case "3":
                return RequestType.SETTINGS_ISSUE;
            case "4":
                return RequestType.ORDER_NOT_RECEIVED;
            default:
                System.out.println(RED + "Invalid choice!" + RESET);
                return null;
        }
    }

    private String getRequestText(Scanner scanner) {
        System.out.println(BLUE + "Enter your request text:" + RESET);
        return scanner.nextLine();
    }

    private void registerRequest(User user, RequestType requestType, String requestText) {
        Request request = new Request(requestType, requestText, user.getEmail());
        user.setRequestList(request);

        FirstMenu main = new FirstMenu();
        main.addallRequest(request);

        System.out.println(GREEN + "Request registered successfully." + RESET);
    }

    private void seeRequest(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Request> list = user.getRequestList();
        if (list.isEmpty()) {
            System.out.println(RED + "not any" + RESET);
            return;
        }
        int num = 0;
        for (Request re : list) {
            System.out.println(num + "--" + re.toString());
            num++;
        }

        System.out.println(BLUE + "which one?" + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.println(list.get(choice));
    }
}
