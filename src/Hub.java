public class Hub <T>{
    private T deviceType;

    public Hub(T deviceType) {
        this.deviceType = deviceType;
    }

    public T getDeviceType(){
        return this.deviceType;
    }
    public void statusReport(){
        if (deviceType == null) {
            System.out.println("Hub is empty");
        }
        else {
            System.out.println("Hub contains" + getDeviceType());
        }
    }
}
