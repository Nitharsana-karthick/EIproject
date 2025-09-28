import java.util.Scanner;

// Product Interface
interface Shape {
    void draw();
}

// Concrete Products
class Circle implements Shape { public void draw() { System.out.println("Drawing Circle"); } }
class Square implements Shape { public void draw() { System.out.println("Drawing Square"); } }
class Rectangle implements Shape { public void draw() { System.out.println("Drawing Rectangle"); } }

// Factory
class ShapeFactory {
    public Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("CIRCLE")) return new Circle();
        if (shapeType.equalsIgnoreCase("SQUARE")) return new Square();
        if (shapeType.equalsIgnoreCase("RECTANGLE")) return new Rectangle();
        return null;
    }
}

// Main
public class FactoryDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShapeFactory factory = new ShapeFactory();

        System.out.print("Enter shape type (CIRCLE/SQUARE/RECTANGLE): ");
        String type = sc.nextLine();

        Shape shape = factory.getShape(type);
        if (shape != null) shape.draw();
        else System.out.println("Invalid shape type");

        sc.close();
    }
}
