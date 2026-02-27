public class SmartDeviceRunner {
    public static void main(String[] args){
        SmartDevice watch = new SmartDevice("Apple");
        watch.setPowerOn();
        System.out.println(watch);
        Hub<SmartDevice> hub = new Hub<>(watch);
        hub.statusReport();
    }
}
