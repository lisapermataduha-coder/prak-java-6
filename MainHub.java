public class MainHub {
    public static void main(String[] args) {
        
        System.out.println("---arena bermain---");

        SmartDevice lampu = new SmartLamp("195.123.45");
        lampu.turnOn();

        ((Connectable) lampu).connectWifi();
    }
}
