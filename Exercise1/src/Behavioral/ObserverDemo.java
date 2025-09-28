// package Behavioral;
import java.util.*;
import java.util.Scanner;

// Observer Interface
interface Observer {
    void update(float temperature);
}

// Subject Interface
interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

// WeatherStation class
class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temperature;

    public void registerObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }
    public void notifyObservers() {
        for (Observer o : observers) o.update(temperature);
    }

    public void setTemperature(float temp) {
        this.temperature = temp;
        notifyObservers();
    }
}

// Observer Implementation
class PhoneDisplay implements Observer {
    public void update(float temperature) {
        System.out.println("Phone Display: Temperature updated to " + temperature);
    }
}

class WindowDisplay implements Observer {
    public void update(float temperature) {
        System.out.println("Window Display: Temperature updated to " + temperature);
    }
}

// Main
public class ObserverDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WeatherStation station = new WeatherStation();
        PhoneDisplay phone = new PhoneDisplay();
        WindowDisplay window = new WindowDisplay();

        station.registerObserver(phone);
        station.registerObserver(window);

        System.out.println("Enter number of temperature updates: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter temperature: ");
            float temp = sc.nextFloat();
            station.setTemperature(temp);
        }
        sc.close();
    }
}
