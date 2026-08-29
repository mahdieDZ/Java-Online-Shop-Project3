package ir.ac.kntu;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class SearchProduct {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";

    private List<Product> productList;

    public SearchProduct(List<Product> productList) {
        this.productList = productList;
    }

    public void search(User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        if (productList.isEmpty()) {
            System.out.println(RED + "No products available." + RESET);
            return;
        }

        System.out.println(BLUE + "search based on:" + RESET);
        System.out.println(BLUE + "1.Brand  2.Type  3.Price, Type, Brand  4.return" + RESET);
        String filter = scanner.nextLine().toLowerCase();

        switch (filter) {
            case "1":
                brand(user);
                break;
            case "2":
                type(user);
                break;
            case "3":
                all(user);
                break;
            default:
                return;
        }
    }

    private void brand(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Product> result = new ArrayList<>();

        String brand = scanner.nextLine();

        for (Product pro : productList) {
            if (pro.getBrand().trim().equalsIgnoreCase(brand.trim())) {
                result.add(pro);
            }
        }
        sortAndShow(result, user);
    }

    private void type(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Product> result = new ArrayList<>();
        System.out.println(BLUE + "1.book  2.phone  3.laptop" + RESET);
        String type1 = scanner.nextLine();
        String type = "";
        switch (type1) {
            case "1":
                type = "book";
                break;
            case "2":
                type = "phone";
                break;
            case "3":
                type = "laptop";
                break;
            default:
                return;
        }

        for (Product pro : productList) {
            if (pro.getType().trim().equalsIgnoreCase(type.trim())) {
                result.add(pro);
            }
        }
        sortAndShow(result, user);
    }

    private void all(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        List<Product> result = new ArrayList<>();

        System.out.println(BLUE + "Enter the brand: " + RESET);
        String brand = scanner.nextLine();
        System.out.println(BLUE + "Enter the type: " + RESET);
        String type = scanner.nextLine();
        System.out.println(BLUE + "Price1 & Price2: " + RESET);
        double price1 = Double.parseDouble(scanner.nextLine());
        double price2 = Double.parseDouble(scanner.nextLine());

        for (Product p : productList) {
            double price = p.getPrice();
            if (p.getBrand().trim().equalsIgnoreCase(brand.trim())
                    && p.getType().trim().equalsIgnoreCase(type.trim())
                    && price >= price1 && price <= price2) {
                result.add(p);
            }
        }

        sortAndShow(result, user);
    }

    private void sortAndShow(List<Product> result, User user) {
        Scanner scanner = ScannerWrapper.getScanner();

        if (result.isEmpty()) {
            System.out.println(RED + "not exist" + RESET);
            return;
        }

        result = promptSortOption(scanner, result);
        if (result == null) {
            return;
        }

        displayProducts(result);
        handleAddToCart(scanner, result, user);
    }

    private List<Product> promptSortOption(Scanner scanner, List<Product> result) {
        System.out.println(BLUE + "Do you want to Sort?:" + RESET);
        System.out.println(BLUE + "1. Ascending" + RESET);
        System.out.println(BLUE + "2. Descending" + RESET);
        System.out.println(BLUE + "3. Don't sort" + RESET);
        System.out.println(BLUE + "4. Return" + RESET);

        String choice = scanner.nextLine();
        return switchMethod(choice, result);
    }

    private void displayProducts(List<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ": " + products.get(i));
        }
    }

    private void handleAddToCart(Scanner scanner, List<Product> result, User user) {
        System.out.println(BLUE + "Which one to add to cart? // 0 to stop" + RESET);

        while (true) {
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index == 0) {
                break;
            }

            if (index > 0 && index <= result.size()) {
                Product selected = result.get(index - 1);

                if (selected.getExist() == 0) {
                    System.out.println(RED + "Not available" + RESET);
                } else {
                    user.addToCart(selected);
                }
                break;
            } else {
                System.out.println(RED + "Invalid choice." + RESET);
            }
        }
    }

    private List<Product> switchMethod(String choice, List<Product> result) {
        switch (choice) {
            case "1":
                result.sort(Comparator.comparingDouble(Product::getPrice));
                return result;
            case "2":
                result.sort(Comparator.comparingDouble(Product::getPrice).reversed());
                return result;
            case "3":
                return result;
            case "4":
                return null;
            default:
                return null;
        }
    }
}
