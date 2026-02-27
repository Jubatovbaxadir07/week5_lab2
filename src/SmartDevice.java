public class SmartDevice {
    private String brand;
    private boolean isPowerOn;
    public SmartDevice(String brand){
        this.brand = brand;
        this.isPowerOn = false;
    }
    public void setPowerOn(){
        isPowerOn = true;
    }
    public void setPowerOff(){
        isPowerOn = false;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isPowerOn() {
        return isPowerOn;
    }

    @Override
    public String toString() {
        return "Brand: "+getBrand()+"Device is turned on: "+isPowerOn();
    }
}
