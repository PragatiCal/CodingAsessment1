import java.util.*;

class Device {
    private int id;
    private String deviceIp;
    private String deviceDetails;
    private boolean configChanged;

    public Device(int id, String deviceIp, String deviceDetails, boolean configChanged) {
        this.id = id;
        this.deviceIp = deviceIp;
        this.deviceDetails = deviceDetails;
        this.configChanged = configChanged;
    }

    public int getId() {
        return id;
    }

    public String getDeviceIp() {
        return deviceIp;
    }

    public String getDeviceDetails() {
        return deviceDetails;
    }

    public boolean isConfigChanged() {
        return configChanged;
    }

    public void setConfigChanged(boolean configChanged) {
        this.configChanged = configChanged;
    }
}

class DeviceService {

    private List<Device> devices;

    public DeviceService(List<Device> devices) {
        this.devices = devices;
    }

    public void deviceConfigNotification() {

        System.out.println("\nChecking devices for configuration changes...\n");

        boolean found = false;

        for (Device device : devices) {

            if (device.isConfigChanged()) {
                found = true;

                String jsonNotification = "{\n" +
                        "  \"deviceId\": " + device.getId() + ",\n" +
                        "  \"deviceIp\": \"" + device.getDeviceIp() + "\",\n" +
                        "  \"deviceDetails\": \"" + device.getDeviceDetails() + "\",\n" +
                        "  \"message\": \"Configuration changed for this device\"\n" +
                        "}";

                System.out.println("Notification Triggered:");
                System.out.println(jsonNotification);
                System.out.println();

                // Reset flag after notification
                device.setConfigChanged(false);
            }
        }

        if (!found) {
            System.out.println("No configuration changes found.");
        }
    }
}

public class  Problem2{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Device> deviceList = new ArrayList<>();

        System.out.print("Enter number of devices: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Device " + (i + 1));

            System.out.print("Enter Device ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Device IP: ");
            String ip = sc.nextLine();

            System.out.print("Enter Device Details: ");
            String details = sc.nextLine();

            System.out.print("Has configuration changed? (true/false): ");
            boolean configChanged = sc.nextBoolean();
            sc.nextLine();

            deviceList.add(new Device(id, ip, details, configChanged));
        }

        DeviceService service = new DeviceService(deviceList);

        service.deviceConfigNotification();

        sc.close();
    }
}



