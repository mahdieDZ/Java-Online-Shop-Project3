package ir.ac.kntu;

import java.util.Scanner;
import java.util.List;

public class SellerManager {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";

    public void sellerMenu(Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();
        while (true) {
            showSellerOptions();
            String choice = scanner.nextLine();

            if (handleSellerChoice(choice, seller)) {
                break; // خروج از حلقه در صورت انتخاب Logout
            }
        }
    }

    private void showSellerOptions() {
        System.out.println(BLUE + "\n1. View Products\n2. Add Product\n3. Wallet\n4. Shopping List\n5. Logout" + RESET);
    }

    private boolean handleSellerChoice(String choice, Seller seller) {
        switch (choice) {
            case "1":
                viewProducts(seller);
                break;
            case "2":
                addProduct(seller);
                break;
            case "3":
                wallet(seller);
                break;
            case "4":
                shoppingList(seller);
                break;
            case "5":
                return true;
            default:
                System.out.println(RED + "Invalid choice." + RESET);
        }
        return false;
    }

    private void viewProducts(Seller seller) {
        List<Product> products = seller.getProducts();
        if (products.isEmpty()) {
            System.out.println(RED + "No products yet." + RESET);
        } else {
            for (int i = 0; i < products.size(); i++) {
                System.out.println(i + ". " + products.get(i));
            }
        }
    }

    private void wallet(Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(seller.getWallet());
        System.out.println("Withdrawal from the account? y/n");
        String input = scanner.nextLine();
        if ("n".equalsIgnoreCase(input)) {
            return;
        }
        System.out.println("How much?");
        double pay = scanner.nextDouble();
        seller.withdrawal(pay);
    }

    private void shoppingList(Seller seller) {
        System.out.println(seller.returnProduct());
    }

    private void addProduct(Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();

        String typeChoice = selectProductType(scanner);
        if (typeChoice == null) {
            System.out.println(RED + "Invalid product type." + RESET);
            return;
        }

        String name = inputProductName(scanner);
        double price = inputProductPrice(scanner);
        int exist = inputProductStock(scanner);

        addProductByType(typeChoice, name, price, exist, seller);
    }

    private String selectProductType(Scanner scanner) {
        System.out.println(BLUE + "Select product type:" + RESET);
        System.out.println(BLUE + "1. Book" + RESET);
        System.out.println(BLUE + "2. Mobile" + RESET);
        System.out.println(BLUE + "3. Laptop" + RESET);
        System.out.print(BLUE + "Choice: " + RESET);
        String choice = scanner.nextLine();

        if (!"1".equals(choice) && !"2".equals(choice) && !"3".equals(choice)) {
            return null;
        }
        return choice;
    }

    private String inputProductName(Scanner scanner) {
        System.out.print(BLUE + "Product name: " + RESET);
        return scanner.nextLine();
    }

    private double inputProductPrice(Scanner scanner) {
        System.out.print(BLUE + "Price: " + RESET);
        while (true) {
            try {
                double price = Double.parseDouble(scanner.nextLine());
                if (price < 0) {
                    System.out.println(RED + "Price cannot be negative. Try again." + RESET);
                    continue;
                }
                return price;
            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid number. Try again." + RESET);
            }
        }
    }

    private int inputProductStock(Scanner scanner) {
        System.out.print(BLUE + "Initial stock: " + RESET);
        while (true) {
            try {
                int stock = Integer.parseInt(scanner.nextLine());
                if (stock < 0) {
                    System.out.println(RED + "Stock cannot be negative. Try again." + RESET);
                    continue;
                }
                return stock;
            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid number. Try again." + RESET);
            }
        }
    }

    private void addProductByType(String typeChoice, String name, double price, int exist, Seller seller) {
        switch (typeChoice) {
            case "1":
                book(name, price, exist, seller);
                break;
            case "2":
                mobile(name, price, exist, seller);
                break;
            case "3":
                laptop(name, price, exist, seller);
                break;
            default:
                // اینجا خطا نمیتونه باشه چون قبلا چک شده
                break;
        }
    }

    private void book(String name, double price, int exist, Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();
        FirstMenu main = new FirstMenu();

        System.out.println(BLUE + "Author: " + RESET);
        String author = scanner.nextLine();
        System.out.println(BLUE + "Pages: " + RESET);
        int pages = scanner.nextInt();
        scanner.nextLine();
        System.out.print(BLUE + "Genre: " + RESET);
        String genre = scanner.nextLine();
        System.out.print(BLUE + "Age group (child, teen, adult): " + RESET);
        String group = scanner.nextLine();
        System.out.print(BLUE + "ISBN: " + RESET);
        String isbn = scanner.nextLine();

        Book newBook = new Book(name, price, exist, author, pages, genre, group, isbn, seller);
        seller.addProduct(newBook);
        main.addProduct(newBook);
        System.out.println(GREEN + "Book added successfully." + RESET);
    }

    private void mobile(String name, double price, int exist, Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();
        FirstMenu main = new FirstMenu();

        System.out.print(BLUE + "Brand: " + RESET);
        String brandM = scanner.nextLine();
        System.out.print(BLUE + "Internal memory (GB): " + RESET);
        int memoryM = scanner.nextInt();
        scanner.nextLine();
        System.out.print(BLUE + "RAM (GB): " + RESET);
        int ramM = scanner.nextInt();
        scanner.nextLine();
        System.out.print(BLUE + "Rear camera resolution: " + RESET);
        String rCamera = scanner.nextLine();
        System.out.print(BLUE + "Front camera resolution: " + RESET);
        String fCamera = scanner.nextLine();
        System.out.print(BLUE + "Network (3G,4G,...): " + RESET);
        String network = scanner.nextLine();

        Mobile newMobile = new Mobile(name, price, exist, brandM, memoryM, ramM, rCamera, fCamera, network, seller);
        seller.addProduct(newMobile);
        main.addProduct(newMobile);
        System.out.println(GREEN + "Mobile added successfully." + RESET);
    }

    private void laptop(String name, double price, int exist, Seller seller) {
        Scanner scanner = ScannerWrapper.getScanner();
        FirstMenu main = new FirstMenu();

        System.out.print(BLUE + "Brand: " + RESET);
        String brandL = scanner.nextLine();
        System.out.print(BLUE + "Internal memory (GB): " + RESET);
        int memoryL = scanner.nextInt();
        scanner.nextLine();
        System.out.print(BLUE + "RAM (GB): " + RESET);
        int ramL = scanner.nextInt();
        scanner.nextLine();
        System.out.print(BLUE + "GPU model: " + RESET);
        String gpu = scanner.nextLine();
        System.out.print(BLUE + "Bluetooth? (true/false): " + RESET);
        boolean bluetooth = Boolean.parseBoolean(scanner.nextLine());
        System.out.print(BLUE + "Webcam? (true/false): " + RESET);
        boolean webcam = Boolean.parseBoolean(scanner.nextLine());

        Laptop newLaptop = new Laptop(name, price, exist, brandL, memoryL, ramL, gpu, bluetooth, webcam, seller);
        seller.addProduct(newLaptop);
        main.addProduct(newLaptop);
        System.out.println(GREEN + "Laptop added successfully." + RESET);
    }
}
