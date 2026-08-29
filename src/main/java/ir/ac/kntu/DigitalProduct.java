package ir.ac.kntu;

public class DigitalProduct extends Product {
    private String brand;
    private int memory;
    private int ram;

    public DigitalProduct(String type, String name,Seller seller, int exist, double price, String brand, int memory, int ram) {
        super(type, name, seller, exist, price);
        this.brand = brand;
        this.memory = memory;
        this.ram = ram;
    }

    @Override
    public String getBrand() {
        return brand;
    }

    public int getMemory() {
        return memory;
    }

    public int getRAM() {
        return ram;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    public String toString() {
        return super.toString() + ", brand: " + brand + ", memory: " + memory + ", RAM: " + ram;
    }
}
