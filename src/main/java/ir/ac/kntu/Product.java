package ir.ac.kntu;
import java.util.ArrayList;
import java.util.List;

public class Product {
    private final String type;
    private final String name;
    private int exist;
    private final double price;
    private List<String> ratedBefore;
    private double rate;
    private String province;
    private String seller;

    public Product(String type, String name,Seller seller, int exist, double price) {
        this.type = type;
        this.name = name;
        this.exist = exist;
        this.price = price;
        this.ratedBefore = new ArrayList<>();
        this.rate = 0;
        this.seller = seller.getOfficeId();
        this.province = seller.getProvince();
    }

    public Product(Product other) {
        this.type = other.type;
        this.name = other.name;
        this.exist = other.exist;
        this.price = other.price;
        this.ratedBefore = new ArrayList<>(other.ratedBefore);
        this.rate = other.rate;
    }

    public String getType() {
        return type;
    }

    public String getSeller(){
        return seller;
    }

    public String getProvince() {
        return province;
    }

    public String getBrand() {
        return name;
    }

    public int getExist() {
        return exist;
    }

    public void setExist() {
        if(this.exist>0){
            this.exist--;
        }
    }

    public double getPrice() {
        return price;
    }

    public List<String> getRatedBefore() {
        return ratedBefore;
    }

    public void setRatedBefore(List<String> ratedBefore) {
        this.ratedBefore = ratedBefore;
    }

    public double getRate() {
        return rate;
    }

    private int rateCount = 0;
    public void setRate(double rate) {
        this.rate = ((this.rate * rateCount) + rate) / (++rateCount);
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", rate=" + rate +
                ", exist=" + exist +
                ", seller='" + seller + '\'' +
                ", province='" + province + '\'' +
                '}';
    }

}
