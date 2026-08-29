package ir.ac.kntu;

public class Laptop extends DigitalProduct {
    private String gpu;
    private boolean bluetooth;
    private boolean webcam;

    public Laptop(String name, double price, int exist, String brand, int memory,
                  int ram, String gpu, boolean bluetooth, boolean webcam, Seller seller) {
        super("laptop",name,seller,exist,price, brand, memory, ram);
        this.gpu = gpu;
        this.bluetooth = bluetooth;
        this.webcam = webcam;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public void setBluetooth(boolean bluetooth) {
        this.bluetooth = bluetooth;
    }

    public void setWebcam(boolean webcam) {
        this.webcam = webcam;
    }

    public String getGpu() {
        return gpu;
    }

    public boolean getBluetooth() {
        return bluetooth;
    }

    public boolean getWebcam() {
        return webcam;
    }

    @Override
    public String toString() {
        return super.toString() + ", gpu: " + gpu + ", bluetooth: " + bluetooth + ", webcam: " + webcam;
    }
}
