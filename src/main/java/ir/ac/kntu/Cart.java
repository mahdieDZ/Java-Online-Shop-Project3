package ir.ac.kntu;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Cart {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";

    private List<Transaction> transactionList;
    private List<Seller> seller;

    public Cart(List<Transaction> transactionList, List<Seller> seller) {
        this.transactionList = transactionList;
        this.seller = seller;
    }

    public void menu(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Product> cart = user.getCart();

        if (user.cartIsEmpty()) {
            System.out.println(RED + "Your cart is empty." + RESET);
            return;
        }

        for (int i = 0; i < cart.size(); i++) {
            System.out.println(i + " - " + cart.get(i));
        }

        System.out.println(BLUE + "Do you want to remove any item? (y/n)" + RESET);
        String input = scanner.nextLine();
        if ("y".equalsIgnoreCase(input)) {
            System.out.print(BLUE + "Enter item number to remove: " + RESET);
            int choice2 = scanner.nextInt();
            scanner.nextLine();
            if (choice2 >= 0 && choice2 < cart.size()) {
                cart.remove(choice2);
            }
            if (cart.isEmpty()) {
                System.out.println(RED + "Your cart is now empty." + RESET);
                return;
            }
        }

        System.out.println(BLUE + "Do you want to buy? (y/n)" + RESET);
        input = scanner.nextLine();

        if ("y".equalsIgnoreCase(input)) {
            buy(user, cart);
        }
    }

    private void buy(User user, List<Product> cart) {
        String userProvince = selectAddress(user);
        if (userProvince == null) {
            System.out.println(RED + "No address selected. Purchase cancelled." + RESET);
            return;
        }

        double total = calculateTotalPrice(cart, userProvince);
        if (total > user.getWallet()) {
            System.out.println(RED + "Insufficient funds!" + RESET);
            return;
        }

        processPurchase(user, cart, total);
        paySellers(user, cart, userProvince);
    }

    private double calculateTotalPrice(List<Product> cart, String userProvince) {
        double total = 0;
        boolean sameProvince = true;

        for (Product p : cart) {
            total += p.getPrice();
            p.setExist();
            if (!p.getProvince().equalsIgnoreCase(userProvince)) {
                sameProvince = false;
            }
        }

        if (sameProvince) {
            total /= 3.0;
        }

        return total;
    }

    private void processPurchase(User user, List<Product> cart, double total) {
        user.setWallet(user.getWallet() - total);
        user.setCart(new ArrayList<>());

        Transaction transaction = new Transaction(cart, total, user);
        user.addTransaction(transaction);
        transactionList.add(transaction);
    }

    private String selectAddress(User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println(BLUE + "1. Add new address" + RESET);
        System.out.println(BLUE + "2. Choose from saved addresses" + RESET);
        String choice = scanner.nextLine();

        if ("1".equals(choice)) {
            return handleNewAddress(scanner, user);
        } else {
            return handleExistingAddresses(scanner, user);
        }
    }

    private String handleNewAddress(Scanner scanner, User user) {
        System.out.print(BLUE + "Province: " + RESET);
        String province = scanner.nextLine();
        System.out.print(BLUE + "City: " + RESET);
        String city = scanner.nextLine();
        System.out.print(BLUE + "Type: " + RESET);
        String type = scanner.nextLine();
        System.out.print(BLUE + "Explain: " + RESET);
        String explain = scanner.nextLine();

        Address address = new Address(province, city, type, explain);
        user.addAddress(address);
        return province;
    }

    private String handleExistingAddresses(Scanner scanner, User user) {
        List<Address> addresses = user.getAddress();

        if (addresses == null || addresses.isEmpty()) {
            System.out.println(RED + "Address not available." + RESET);
            return null;
        }

        for (int i = 0; i < addresses.size(); i++) {
            System.out.println(i + " - " + addresses.get(i));
        }

        System.out.print(RED + "Select address number: " + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice >= 0 && choice < addresses.size()) {
            return addresses.get(choice).getProvince();
        } else {
            System.out.println(RED + "Invalid selection." + RESET);
            return null;
        }
    }

    private void paySellers(User user, List<Product> cart, String userProvince) {
        for (Product product : cart) {
            double payment = product.getPrice() * 0.9;
            String productSeller = product.getSeller();

            for (Seller s : seller) {
                if (productSeller.equals(s.getOfficeId())) {
                    s.addToWallet(payment);
                    s.addProduct(user.getEmail(), userProvince, product);
                    break;
                }
            }
        }
    }
}
