package ir.ac.kntu;
public class Mobile extends DigitalProduct {
    private String rCamera;
    private String fCamera;
    private String network;

    public Mobile(String name, double price, int exist, String brand, int memory,
                  int ram, String rCamera, String fCamera, String network, Seller seller) {
        super("phone",name,seller,exist, price, brand, memory, ram );
        this.rCamera = rCamera;
        this.fCamera = fCamera;
        this.network = network;
    }

    public void setRCamera(String rCamera) {
        this.rCamera = rCamera;
    }

    public void setFCamera(String fCamera) {
        this.fCamera = fCamera;
    }

    public void setNetwork(String network) {
        this.network = network;
    }

    public String getRCamera() {
        return rCamera;
    }

    public String getFCamera() {
        return fCamera;
    }

    public String getNetwork() {
        return network;
    }

    @Override
    public String toString() {
        return super.toString() + ", rear camera: " + rCamera + ", front camera: " + fCamera +
                ", network: " + network;
    }
}