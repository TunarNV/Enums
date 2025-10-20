import shape.entity.Shape;
import shape.enums.ShapeType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sidesCount;
        while (true) {
            System.out.print("Please Input Sides Count (3 = TRIANGLE, 4 = SQUARE/RECTANGLE): ");
            sidesCount = sc.nextInt();
            sc.nextLine();

            if (ShapeType.fromSides(sidesCount) != null) {
                break;
            } else {
                System.out.println("UNKOWN SIDES COUNT! PLEASE INPUT 3 or 4.");
            }
        }
        System.out.print("Please Input One Side Length: ");
        double sideLength = sc.nextDouble();
        sc.nextLine();

        Shape shape = new Shape(sidesCount,sideLength);

        System.out.print("Enter command (area/perimeter): ");
        String command = sc.nextLine().trim().toLowerCase();
        switch (command) {
            case "area":
                System.out.println("Area of the figure: " + shape.CalculationOfArea());
                break;
            case "perimeter":
                System.out.println("Perimeter of the figure: " + shape.CalculationOfPermeter());
                break;
            default:
                System.out.println("Unknown command! Please enter 'sahe' or 'perimetr'.");
                break;
        }

        System.out.println("Do you want show figure info? (yes/no)");
        String choice = sc.nextLine();
        if (choice.equalsIgnoreCase("yes")){
            shape.printInfo();
        }

    }
}