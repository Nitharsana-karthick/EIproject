import java.util.Scanner;

// Existing class
class Volt {
    private int volts;
    public Volt(int v) { volts = v; }
    public int getVolts() { return volts; }
}

// Target interface
interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
}

// Adapter Implementation
class Socket {
    public Volt getVolt() { return new Volt(120); }
}

class SocketAdapterImpl implements SocketAdapter {
    private Socket socket = new Socket();
    public Volt get120Volt() { return socket.getVolt(); }
    public Volt get12Volt() { return new Volt(socket.getVolt().getVolts() / 10); }
}

// Main
public class AdapterDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SocketAdapter adapter = new SocketAdapterImpl();

        System.out.print("Enter required voltage (12 or 120): ");
        int voltage = sc.nextInt();

        if (voltage == 12) System.out.println("Output Voltage: " + adapter.get12Volt().getVolts());
        else if (voltage == 120) System.out.println("Output Voltage: " + adapter.get120Volt().getVolts());
        else System.out.println("Invalid voltage");

        sc.close();
    }
}
