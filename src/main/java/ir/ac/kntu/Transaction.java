package ir.ac.kntu;

import java.time.LocalDateTime;
import java.util.List;
//import java.util.ArrayList;
import java.time.LocalDate;



public class Transaction {
    private List<Product> productList;
    private double totalPrice;
    private User buyer;
    private LocalDateTime timestamp; 
    private User user; 

    public Transaction(List<Product> productList, double totalPrice, User buyer) {
        this.productList = productList;
        this.totalPrice = totalPrice;
        this.buyer = buyer;
        this.timestamp = LocalDateTime.now();  
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<Product> getCart(){
        return productList;
    }

    public LocalDate getDate(){
        return timestamp.toLocalDate();
    }



    public String getEmail(){
        return user.getEmail();
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "products=" + productList +
                ", total=" + totalPrice +
                ", buyer=" + buyer.getEmail() +
                ", time=" + timestamp +
                '}';
    }
}
