// package Behavioral;
import java.util.Scanner;

// Strategy interface
interface PaymentStrategy {
    void pay(int amount);
}

// Concrete Strategies
class CreditCardPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}

// Context
class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    public void checkout(int amount) {
        paymentStrategy.pay(amount);
    }
}

// Main
public class StrategyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        System.out.print("Enter payment method (1 for Credit Card, 2 for PayPal): ");
        int choice = sc.nextInt();
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        if (choice == 1) cart.setPaymentStrategy(new CreditCardPayment());
        else cart.setPaymentStrategy(new PayPalPayment());

        cart.checkout(amount);
        sc.close();
    }
}
