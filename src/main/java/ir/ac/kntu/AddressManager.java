package ir.ac.kntu;


import java.util.List;
import java.util.Scanner;

public class AddressManager {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";


    public void manage(User user){
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println(GREEN + "1. Add new address   2. Edit existing address" + RESET);
        String choice = scanner.nextLine();

        switch(choice){
            case "1":
                add(user);
                break;
            case "2":
                edite(user);
                break;
            default:
                return;
        }
    }

    private void add(User user){
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.print(BLUE + "City? " + RESET);
        String city = scanner.nextLine();

        System.out.print(BLUE + "Type? (e.g., Home, Work) " + RESET);
        String type = scanner.nextLine();

        System.out.print(BLUE + "Province? " + RESET);
        String province = scanner.nextLine();

        System.out.print(BLUE + "Description? " + RESET);
        String explain = scanner.nextLine();

        Address newAddress = new Address(city, type, province, explain);
        user.addAddress(newAddress);
        System.out.println(GREEN + "Address added successfully." + RESET);
    }

    private void edite(User user){
        Scanner scanner = ScannerWrapper.getScanner();
        List<Address> addresses = user.getAddress();

        if(addresses.isEmpty()){
            System.out.println(RED + "not any address" + RESET);
            return;
        }

        for(int i = 0; i < user.getAddress().size(); i++) {
            System.out.println(i + "--" + user.getAddress().get(i));
        }

        System.out.println(GREEN + "which one? " + RESET);
        int choice = scanner.nextInt();
        scanner.nextLine();

        if(choice >= user.getAddress().size() || choice < 0) {
            System.out.println(RED + "wrong choice" + RESET);
            return;
        }

        Address address = addresses.get(choice);

        System.out.println(GREEN + "What do you want to edit?" + RESET);
        System.out.println(BLUE + "1. Type  2. Province  3. City  4. Description" + RESET);
        String field = scanner.nextLine();
        editAddress(address, field);

        System.out.println(GREEN + "Address updated successfully." + RESET);
    }

    private void editAddress(Address address, String field) {
        Scanner scanner = ScannerWrapper.getScanner();

        switch (field){
            case "1":
                System.out.print(BLUE + "New type: " + RESET);
                address.setType(scanner.nextLine());
                break;
            case "2":
                System.out.print(BLUE + "New province: " + RESET);
                address.setProvince(scanner.nextLine());
                break;
            case "3":
                System.out.print(BLUE + "New city: " + RESET);
                address.setCity(scanner.nextLine());
                break;
            case "4":
                System.out.print(BLUE + "New description: " + RESET);
                address.setExplain(scanner.nextLine());
                break;
            default:
                System.out.println(RED + "Invalid choice." + RESET);
                return;
        }

    }
}