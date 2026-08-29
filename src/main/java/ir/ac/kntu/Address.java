package ir.ac.kntu;

public class Address {
    private String city;
    private String type;
    private String province;
    private String explain;

    public Address(String city, String type, String province, String explain) {
        this.city = city;
        this.type = type;
        this.province = province;
        this.explain = explain;
    }

    // Getters & Setters

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getExplain() {
        return explain;
    }

    public void setExplain(String explain) {
        this.explain = explain;
    }

    @Override
    public String toString() {
        return type + " address in " + city + ", " + province + " (" + explain + ")";
    }
}