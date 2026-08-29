package ir.ac.kntu;
import java.util.ArrayList;
import java.util.List;

public class Seller {
    private String lastName;
    private String phone;
    private String password;
    private String personId;
    private String officeId;
    private String province;
    private String response;
    private String userName;
    private String title;
    private double wallet;
    //private Request re;

    private boolean accepted = false;
    private List<Product> productList;
    private List<Sell> sellerProducts;

    public Seller(String name, String lastName, String phone, String password, String personId, String province, String title) {
        this.userName = name;
        this.lastName = lastName;
        this.phone = phone;
        this.password = password;
        this.personId = personId;
        this.province = province;
        this.wallet = 0.00;
        this.title = title;
        productList = new ArrayList<>();
        sellerProducts = new ArrayList<>();
        RandomOfficeId ree=new RandomOfficeId();
        this.officeId = ree.setOfficeId();
    }
    public Seller(){}

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void addToWallet(double amount) {
        this.wallet += amount;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setName(String name) {
        this.userName = name;
    }

    public void setReason(String response) {
        this.response = response;
    }

    public boolean checkLogin(String inputPersonId, String inputPassword) {
        return this.personId.equals(inputPersonId) && this.password.equals(inputPassword);
    }

    public void withdrawal(double amount){
        this.wallet -= amount;
    }

    public void setAccepted(boolean accepted) {
        this.accepted = accepted;
    }

    public boolean getAccepted() {
        return accepted;
    }

    public void setProvince(String province) {
        this.province = province;
    }


    public String getOfficeId() {
        return officeId;
    }

    public String getTitle(){
        return title;
    }

    public String getResponse(){
        return response;
    }

    public String getProvince() {
        return province;
    }

    public String getPhone(){
        return phone;
    }

    public String getPassword(){
        return password;
    }

    public void addProduct(String email, String province, Product product){
        Sell newProduct =new Sell(email, province, product);
        System.out.println(newProduct);
        sellerProducts.add(newProduct);
    }

    public List<Sell> returnProduct(){
        List<Sell> deepCopyList = new ArrayList<>();
        for (Sell sell : sellerProducts) {
            deepCopyList.add(new Sell(sell));
        }
        return deepCopyList;
    }


    public void addProduct(Product  product) {
        this.productList.add(product);
    }

    public List<Product> getProducts() {
        List<Product> deepCopyList = new ArrayList<>();
        for (Product product : productList) {
            deepCopyList.add(new Product(product));
        }
        return deepCopyList;
    }

    public String getSellerId() {
        return personId;
    }

    public String getUsername() {
        return userName;
    }

    public double getWallet(){
        return wallet;
    }


    @Override
    public String toString() {
        return "userName" + userName + "--" +
                ", lastName='" + lastName + "--" +
                ", phone='" + phone + "--" +
                ", personId='" + personId + "--" +
                ", officeId='" + officeId + "--" +
                ", province='" + province + "--" +
                ", title='" + title + "--" +
                ", wallet=" + wallet;
    }
}