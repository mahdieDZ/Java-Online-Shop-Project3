package ir.ac.kntu;

//package ir.ac.kntu;

import java.util.ArrayList;
import java.util.List;


public class User {
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private String password;
    private double wallet;
    private List <Product> cart;
    private List <Address> addressList;
    private List <Request> requestList;
    private List <Transaction> transactionList;

    public User(String name, String lastName, String email, String phone, String password) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.cart = new ArrayList<>();
        this.addressList = new ArrayList<>();
        this.requestList = new ArrayList<>();
        this.transactionList = new ArrayList<>();
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public double getWallet(){
        return wallet;
    }

    public List <Address> getAddress(){
        return addressList;
    }

    public List <Request> getRequestList(){
        return requestList;
    }

    public List <Transaction> getTransactionList(){
        return transactionList;
    }

    public List <Product> getCart(){
        return cart;
    }



    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void  setWallet(double wallet){
        this.wallet = wallet;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRequestList(Request request){
        requestList.add(request);
    }

    public void addToCart(Product pro){
        cart.add(pro);
    }

    public void addAddress(Address pro){
        addressList.add(pro);
    }

    public void setCart(List<Product> cart) {
        this.cart = cart;
    }

    public boolean cartIsEmpty(){
        return (cart == null || cart.isEmpty());
    }

    public void addTransaction(Transaction transaction){
        transactionList.add(transaction);
    }


    @Override
    public String toString() {
        return name + " " + lastName + " - " + email + " - " + phone;
    }
}