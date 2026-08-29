package ir.ac.kntu;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class FirstMenu{

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";

    private static List<User> userList = new ArrayList<>();
    //نشون دادن محصولات
    private static List<Product> productList = new ArrayList<>();
    //نشون دادن سفارشات کلش
    private static List<Transaction> transactionList = new ArrayList<>();
    //لیست ادمینا
    private static List<Admin> adminList = new ArrayList<>();
    private static List<Seller> sellerList = new ArrayList<>();

    private static List<Request> allRequest = new ArrayList<>();

    public void addallRequest(Request request){
        allRequest.add(request);
    }

    public List<Request> getAllRequest(){
        return allRequest;
    }

    public List<Seller> getSellerList(){
        return sellerList;
    }

    public void setSellerList(List <Seller> sellerList){
        this.sellerList=sellerList;
    }

    public void addProduct(Product product){
        productList.add(product);
    }


    public void run() {
       Scanner scanner = ScannerWrapper.getScanner();
       String choice;

       do {
        System.out.println(BLUE + "1- User" + RESET);
        System.out.println(BLUE + "2- Seller" + RESET);
        System.out.println(BLUE + "3- Admin" + RESET);
        System.out.println(BLUE + "4- Quit" + RESET);
        choice = scanner.nextLine();

        switch (choice) {
            case "1":
                user();
                break;
            case "2":
                seller();
                break;
            case "3":
                Admin admin = admin();
                if (admin != null) {
                    admin.showMenu(transactionList, allRequest);
                } else {
                    System.out.println(RED + "Invalid admin" + RESET);
                }
                break;
            default:
                System.out.println(RED + "Invalid choice. Please try again." + RESET);
                break;
        }
    } while (!choice.equals("4"));

    ScannerWrapper.closeScanner();
   }


    private void registerseller(){

        Scanner scanner = ScannerWrapper.getScanner();
        Valid valid = new Valid();
        System.out.println(BLUE + "1. Name" +RESET );
        String name = scanner.nextLine();
        System.out.println(BLUE +"2. Last Name" + RESET);
        String lastName = scanner.nextLine();
        System.out.println(BLUE +"3.province"+ RESET);
        String email = scanner.nextLine();
        System.out.println(BLUE+ "4. Phone" + RESET);
        String phone = scanner.nextLine();
        if (valid.sellerNumber(sellerList, phone) || !valid.validNumber(phone)) {
            System.out.println(RED +"Phone invalid or already exists!" + RESET);
            return;
        }
        System.out.println(BLUE+ "5. personId" + RESET);
        String personId = scanner.nextLine();
        if(valid.personId(sellerList,personId)){
            System.out.println(RED + "already exist" + RESET);
            return;
        }
        System.out.println(BLUE+ "6. title" + RESET);
        String title = scanner.nextLine();
        if(valid.title(sellerList,  title)){
            System.out.println(RED +  "already exust" + RESET);
            return;
        }
        System.out.println(BLUE +"7. Password"+ RESET);
        String password = scanner.nextLine();
        if (valid.sellerPassword(sellerList,password) || !valid.validPassword(password)) {
            System.out.println(RED +"Password invalid or already exists!" + RESET);
            return;
        }

        Seller seller = new Seller(name, lastName, phone, password, personId, email, title);
        sellerList.add(seller);
        System.out.println(seller.getOfficeId());
        System.out.println(GREEN + "added" + RESET);


    }

    private void seller() {
        Scanner scanner = ScannerWrapper.getScanner();

        System.out.println(BLUE +"officeId?" + RESET);
        String officeId = scanner.nextLine();

        System.out.println(BLUE +"userName?" + RESET);
        String userName = scanner.nextLine();
        Seller seller = null;

        for(Seller s : sellerList){
            if(s.getOfficeId().equals(officeId) && s.getUsername().equals(userName)){
                seller = s;
            }
        }
        if(seller == null){
            System.out.println("seller  doesn't exist");
            return;
        }

        if(seller.getAccepted()){
            SellerManager manager = new SellerManager();
            manager.sellerMenu(seller);
        }else {
            System.out.println(RED +"admin didn't accept you!" + RESET);
            if(seller.getResponse()!=null){
                System.out.println(seller.getResponse().toString());
                System.out.println(BLUE +"edite? y/n" + RESET);
                String answer = scanner.nextLine();
                if("y".equalsIgnoreCase(answer)) {
                    edite(seller);
                }
            }
        }


    }

    private void edite(Seller seller){
        Scanner scanner = ScannerWrapper.getScanner();
        Valid valid = new Valid();
        System.out.println(BLUE + "1. Name" +RESET );
        System.out.println(BLUE +"2. Last Name" + RESET);
        System.out.println(BLUE +"3.province"+ RESET);
        System.out.println(BLUE+ "4. Phone" + RESET);
        System.out.println(BLUE +"5. Password"+ RESET);
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                String name = scanner.nextLine();
                seller.setName(name);
                break;
            case "2":
                System.out.print(BLUE +"New Last Name: "+ RESET);
                String lastName = scanner.nextLine();
                seller.setLastName(lastName);
                break;
            case "3":
                System.out.print(BLUE +"New province: "+RESET);
                String email = scanner.nextLine();
                seller.setProvince(email);
                break;
            case "4":
                System.out.print(GREEN+"New Phone: "+RESET);
                String phone = scanner.nextLine();
                if (numberExist(phone) || !valid.validNumber(phone)) {
                    System.out.println(RED +"Phone invalid or already exists!" + RESET);
                    return;
                }
                seller.setPhone(phone);
                break;
            case "5":
                System.out.print(BLUE +"New Password: "+RESET);
                String password = scanner.nextLine();
                if (passwordExist(password) || !valid.validPassword(password)) {
                    System.out.println(RED +"Password invalid or already exists!" + RESET);
                    return;
                }
                seller.setPassword(password);
                break;
            default:
                System.out.println(RED +"Invalid choice."+RESET);
                return;
        }
        System.out.println(GREEN +"Information updated successfully."+RESET);
    }

    private void user() {
        Scanner scanner = ScannerWrapper.getScanner();
        while (true) {
            System.out.println(BLUE+"1-Register"+RESET);
            System.out.println(BLUE +"2-Login"+RESET );
            System.out.println(BLUE+"3-Back"+RESET );
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    User thisUser = login();
                    if (thisUser != null){
                        userMenu(thisUser);
                    }else{
                        System.out.println(RED+"not exist!!"+RESET);
                    }
                    break;
                default:
                    return;
            }
        }


    }


    private void userMenu(User user) {
        Scanner scanner = ScannerWrapper.getScanner();
        while (true) {
            System.out.println(BLUE+ "Enter your command : "+RESET);
            System.out.println(BLUE +"1. Find product"+RESET );
            System.out.println( BLUE+"2. Cart"+RESET);
            System.out.println(BLUE +"3. Address"+RESET);
            System.out.println(BLUE+"4. Wallet"+RESET);
            System.out.println(BLUE+"5. Orders"+RESET);
            System.out.println(BLUE+"6. Settings"+RESET );
            System.out.println(BLUE+"7. Admin"+RESET);
            System.out.println(RED+"8. Back"+RESET);

            String command = scanner.nextLine();
            switch (command) {
                case "1":
                    SearchProduct product = new SearchProduct(productList);
                    product.search(user);
                    break;
                case "2":
                    Cart cart = new Cart(transactionList, sellerList);
                    cart.menu(user);
                    break;
                case "3":
                    AddressManager address = new AddressManager();
                    address.manage(user);
                    break;
                case "4":
                    Wallet wallet = new Wallet();
                    wallet.manageWallet(user);
                    break;
                case "5":
                    Order order = new Order();
                    order.manage(user);
                    break;
                case "6":
                    settings(user);
                    break;
                case "7":
                    RequestManage request = new RequestManage();
                    request.requestMenu(user);
                    break;
                default:
                    return;
            }
        }

    }

    public void settings(User user) {
        System.out.println(user.toString());
        Scanner scanner = ScannerWrapper.getScanner();
        Valid valid = new Valid();
        System.out.println(BLUE+"Edit :"+RESET);
        System.out.println(BLUE+ "1. Name"+RESET );
        System.out.println(BLUE+"2. Last Name"+RESET);
        System.out.println(BLUE+"3. Email"+RESET );
        System.out.println(BLUE+ "4. Phone"+RESET);
        System.out.println(BLUE+"5. Password"+RESET);
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                String name = scanner.nextLine();
                user.setName(name);
                break;
            case "2":
                String lastName = scanner.nextLine();
                user.setLastName(lastName);
                break;
            case "3":
                String email = scanner.nextLine();
                if (emailExist(email) || !valid.validEmail(email)) {
                    System.out.println(RED+"Email invalid or already exists!"+RESET);
                    return;
                }
                user.setEmail(email);
                break;
            case "4":
                String phone = scanner.nextLine();
                if (numberExist(phone) || !valid.validNumber(phone)) {
                    System.out.println(RED+"Phone invalid or already exists!"+RESET);
                    return;
                }
                user.setPhone(phone);
                break;
            case "5":
                String password = scanner.nextLine();
                if (passwordExist(password) || !valid.validPassword(password)) {
                    System.out.println(RED+"Password invalid or already exists!"+RESET);
                    return;
                }
                user.setPassword(password);
                break;
            default:    return;
        }
        System.out.println(GREEN+"Information updated successfully."+RESET);
    }


    public static void register() {
        Scanner scanner = ScannerWrapper.getScanner();
        Valid valid = new Valid();
        System.out.println(BLUE+"Enter your Name?"+RESET);
        String name = scanner.nextLine();
        System.out.println(BLUE+"Enter your LastName?"+RESET);
        String lastName = scanner.nextLine();
        System.out.println(BLUE+"Enter your Email?"+RESET);
        String email = scanner.nextLine();
        if (emailExist(email) || !valid.validEmail(email)) {
            System.out.println(RED+"email!!"+RESET);
            return;
        }
        System.out.println(BLUE+"Enter your PhoneNumber?"+RESET);
        String phoneNumber = scanner.nextLine();
        if (numberExist(phoneNumber) || !valid.validNumber(phoneNumber)) {
            System.out.println(RED+"phonenumber!!"+RESET);
            return;
        }
        System.out.println(BLUE+"Enter your Password?"+RESET );
        String password = scanner.nextLine();
        if (passwordExist(password) || !valid.validPassword(password)) {
            System.out.println(RED+"passeord!!"+RESET);
            return;
        }

        User user = new User(name, lastName, email, phoneNumber, password);
        userList.add(user);
        System.out.println(GREEN+"Registration successful"+RESET);
    }


    private static boolean emailExist(String email) {
        for (User u : userList) {
            if (u.getEmail().equals(email)){
                return true;
            }

        }
        return false;
    }

    private static boolean numberExist(String phone) {
        for (User u : userList) {
            if (u.getPhone().equals(phone)){
                return true;
            }

        }
        return false;
    }

    private static boolean passwordExist(String password) {
        for (User u : userList) {
            if (u.getPassword().equals(password)){
                return true;
            }

        }
        return false;
    }

    public static User login() {
        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE+"Search based on: 1 - PhoneNumber | 2 - Email"+RESET);
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                System.out.println(BLUE+"Enter phone:"+RESET);
                String phone = scanner.nextLine();
                for (User u : userList) {
                    if (u.getPhone().equals(phone)) {
                        return u;
                    }
                }
                break;
            case "2":
                System.out.println(BLUE+"Enter email:"+RESET);
                String email = scanner.nextLine();
                for (User u : userList) {
                    if (u.getEmail().equals(email)) {
                        return u;
                    }
                }
                break;
            default: System.out.println("invalid choice");
        }
        return null;
    }


    public static Admin admin() {
        adminList.add(new Admin("pass123", "alice"));

        Scanner scanner = ScannerWrapper.getScanner();
        System.out.println(BLUE+"Username:"+RESET);
        String username = scanner.nextLine();
        System.out.println(BLUE+"Password:"+RESET);
        String password = scanner.nextLine();
        for (Admin ad : adminList) {
            if (ad.getPassword().equals(password) && ad.getUsername().equals(username)) {
                return ad;
            }
        }
        return null;
    }


}