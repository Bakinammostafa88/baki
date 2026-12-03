import java.util.Scanner;

class Rectangle {
    // a) Private instance variables
    private double length;
    private double width;

    // b) Unparameterized constructor
    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }

    // b) Parameterized constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // c) Calculate and return area
    public double calculateArea() {
        return length * width;
    }

    // d) Check if the rectangle is a square
    public boolean isSquare() {
        return length == width;
    }

    // e) Accessor (getter) methods
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // f) Read dimensions from the user
        System.out.print("Enter rectangle length: ");
        double length = input.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = input.nextDouble();

        // Create object using parameterized constructor
        Rectangle rect = new Rectangle(length, width);

        // Display all information
        System.out.println("\n--- Rectangle Information ---");
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Is Square: " + rect.isSquare());

        input.close();
    }
}