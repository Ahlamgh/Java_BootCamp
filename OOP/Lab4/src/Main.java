import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option ;
        try {
            do {
                System.out.println("\nenter shape that you want calculate its area and circumference:");
                System.out.println("1- Circle ");
                System.out.println("2- Rectangle");
                System.out.println("3- Equilateral triangle");
                System.out.println("4- Exit");
                System.out.print("enter your option: ");
                option = input.nextInt();
                switch (option) {
                    case 1:
                        System.out.print("enter radius: ");
                        double radius = input.nextDouble();
                        if( radius <= 0)
                            throw new Exception(" radius must be a number > 0");
                        Circle circle = new Circle(radius);
                        System.out.printf("the area of Circle : %.2f\n", circle.calculateArea());
                        System.out.printf("Circumference of Circle : %.2f\n", circle.calculateCircumference());
                        break;
                    case 2:
                        System.out.print("enter width: ");
                        double width = input.nextDouble();
                        if( width <= 0)
                            throw new Exception(" width must be a number > 0");
                        System.out.print("enter height: ");
                        double heightRec = input.nextDouble();
                        if( heightRec <= 0)
                            throw new Exception(" height must be a number > 0");
                        Rectangle rec = new Rectangle(width, heightRec);
                        System.out.printf("the area of Equilateral triangle : %.2f\n", rec.calculateArea());
                        System.out.printf("Perimeter of Equilateral triangle (using height): %.2f\n", rec.calculateCircumference());
                        break;
                    case 3:
                        System.out.print("enter base: ");
                        double base = input.nextDouble();
                        if( base <= 0)
                            throw new Exception("base must be a number > 0");
                        System.out.print("enter height: ");
                        double height = input.nextDouble();
                        if( height <= 0)
                            throw new Exception(" height must be a number > 0");
                        Tringle tringle = new Tringle(base, height);
                        System.out.printf("the area of Equilateral triangle : %.2f\n", tringle.calculateArea());
                        System.out.printf("Perimeter of Equilateral triangle (using height): %.2f\n", tringle.calculateCircumference());
                        break;
                    default:
                        System.out.println("invalid option");
                }
            } while (option != 4);
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
            System.out.print("enter your option: ");
            option = input.nextInt();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.print("enter your option: ");
            option = input.nextInt();
        }
    }//main
}