import java.util.Scanner;

class Logger {
    private static Logger instance;
    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Logger logger = Logger.getInstance();

        System.out.print("Enter a message to log: ");
        String msg = sc.nextLine();
        logger.log(msg);

        System.out.print("Enter another message to log: ");
        String msg2 = sc.nextLine();
        logger.log(msg2);

        sc.close();
    }
}
