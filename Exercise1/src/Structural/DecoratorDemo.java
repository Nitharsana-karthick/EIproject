import java.util.Scanner;

// Component
interface Coffee {
    String getDescription();
    double getCost();
}

// Concrete Component
class SimpleCoffee implements Coffee {
    public String getDescription() { return "Simple Coffee"; }
    public double getCost() { return 5.0; }
}

// Decorator
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
}

// Concrete Decorators
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + ", Milk"; }
    public double getCost() { return coffee.getCost() + 2.0; }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) { super(coffee); }
    public String getDescription() { return coffee.getDescription() + ", Sugar"; }
    public double getCost() { return coffee.getCost() + 1.0; }
}

// Main
public class DecoratorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coffee coffee = new SimpleCoffee();

        System.out.print("Add Milk? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) coffee = new MilkDecorator(coffee);

        System.out.print("Add Sugar? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) coffee = new SugarDecorator(coffee);

        System.out.println("Your Coffee: " + coffee.getDescription());
        System.out.println("Total Cost: " + coffee.getCost());

        sc.close();
    }
}
