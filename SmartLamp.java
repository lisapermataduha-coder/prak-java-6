public class SmartLamp extends SmartDevice implements Connectable {

    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }

    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan ip " + ipAddress);
    }
}
