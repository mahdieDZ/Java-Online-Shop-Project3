package ir.ac.kntu;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Order {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";

    public void manage(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Transaction> list = user.getTransactionList();

        if (list.isEmpty()) {
            System.out.println(RED + "Not found any transactions." + RESET);
            return;
        }

        Transaction selectedTransaction = selectTransaction(list, scanner);
        if (selectedTransaction == null) {
            return;
        }

        if (!wantsToRate(scanner)) {
            return;
        }

        Product selectedProduct = selectProductFromTransaction(selectedTransaction, scanner);
        if (selectedProduct != null) {
            rate(user, selectedProduct);
        }
    }

    private Transaction selectTransaction(List<Transaction> list, Scanner scanner) {
        int num = 0;
        for (Transaction tr : list) {
            System.out.println("Transaction " + num + ": " + tr);
            num++;
        }

        System.out.println(BLUE + "Which transaction?" + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice < 0 || choice >= list.size()) {
            System.out.println(RED + "Invalid transaction choice." + RESET);
            return null;
        }

        return list.get(choice);
    }

    private boolean wantsToRate(Scanner scanner) {
        System.out.println(BLUE + "Do you want to rate a product in this transaction? (y/n)" + RESET);
        String answer = scanner.nextLine();
        return "y".equalsIgnoreCase(answer);
    }

    private Product selectProductFromTransaction(Transaction transaction, Scanner scanner) {
        List<Product> products = new ArrayList<>(transaction.getCart());

        int num = 0;
        for (Product pr : products) {
            System.out.println(num + "--" + pr);
            num++;
        }

        System.out.println(BLUE + "Which product?" + RESET);
        int productIndex = scanner.nextInt();
        scanner.nextLine();

        if (productIndex < 0 || productIndex >= products.size()) {
            System.out.println(RED + "Invalid product choice." + RESET);
            return null;
        }

        return products.get(productIndex);
    }

    private void rate(User user, Product product) {
        Scanner scanner = ScannerWrapper.getScanner();
        String email = user.getEmail();

        List<String> ratedBefore = product.getRatedBefore();
        if (ratedBefore == null) {
            ratedBefore = new ArrayList<>();
        }

        if (ratedBefore.contains(email)) {
            System.out.println(RED + "You already rated this product." + RESET);
            return;
        }

        System.out.println(GREEN + "Enter rating (e.g. 1 to 5):" + RESET);
        int rating = scanner.nextInt();
        scanner.nextLine();

        product.setRate(rating);
        ratedBefore.add(email);
        product.setRatedBefore(ratedBefore);

        System.out.println(RED + "Rating submitted!" + RESET);
    }
}
