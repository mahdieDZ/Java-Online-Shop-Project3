package ir.ac.kntu;
public class Sell{

    private String email;
    private String province;
    private Product product;

    public Sell(String email, String province, Product product){
        this.email = email;
        this.province = province;
        this.product = product;
    }

    public Sell(Sell other) {
        this.email = other.email;
        this.province = other.province;
        this.product = other.product;
    }

    @Override
    public String toString() {
        return "Sell{" +
                "email='" + email + '\'' +
                ", province='" + province + '\'' +
                ", product=" + product +
                '}';
    }
}