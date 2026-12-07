import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //try to use all methods:
        Scanner input = new Scanner(System.in);
        int option;
        do {
            System.out.println("\n===== Shapes =====");
            System.out.println("1. Shape");
            System.out.println("2. Circle");
            System.out.println("3. Rectangle");
            System.out.println("4. Square");
            System.out.println("5. Exit");

            System.out.print("Enter your option: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    testShape(input);
                    break;
                case 2:
                    testCircle(input);
                    break;
                case 3:
                    testRectangle(input);
                    break;
                case 4:
                    testSquar(input);
                    break;
                case 5:
                    System.out.println("goodbye");
                    break;
                default:
                    System.out.println("invalid option");
            }
        } while (option != 5); //end while
    }//end main

    //test Shape:
    public static void testShape(Scanner input) {
        Shape shape;
        System.out.println("\n1. default constructor");
        System.out.println("2. custom constructor");

        System.out.print("choose constructor: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                shape = new Shape();
                break;
            case 2:
                System.out.print("enter color: ");
                String color = input.next();

                System.out.print("filled (true/false): ");
                boolean filled = input.nextBoolean();

                shape = new Shape(color, filled);
                break;

            default:
                System.out.println("invalid choice");
                //break;
                return;
        }

        // getters
        System.out.println("Color: " + shape.getColor());
        System.out.println("Filled: " + shape.isFilled());

        System.out.println(shape.toString());

        // setters
        System.out.print("Enter new color: ");
        shape.setColor(input.next());

        System.out.print("Enter new filled status: ");
        shape.setFilled(input.nextBoolean());

        System.out.println("Updated Shape:");
        System.out.println(shape.toString());
    }//end shap

    //Circle shape:
    public static void testCircle(Scanner input) {

        Circle circle;

        System.out.println("\n1. default constructor");
        System.out.println("2. radius constructor");
        System.out.println("3. full constructor");

        System.out.print("choose constructor: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                circle = new Circle();
                break;
            case 2:
                System.out.print("enter radius: ");
                double radius = input.nextDouble();
                circle = new Circle(radius);
                break;
            case 3:
                System.out.print("enter radius: ");
                double r = input.nextDouble();
                System.out.print("enter color: ");
                String color = input.next();
                System.out.print("filled (true/false): ");
                boolean filled = input.nextBoolean();
                circle = new Circle( color, filled,r);
                break;
            default:
                System.out.println("invalid choice");
                return;
        }

        // getters
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Color: " + circle.getColor());
        System.out.println("Filled: " + circle.isFilled());
        System.out.println("Circle Area: " + circle.getArea());
        System.out.println("Circle Perimeter: " + circle.getPerimeter());
        System.out.println(circle.toString());

        // setters
        System.out.print("enter new radius: ");
        circle.setRadius(input.nextDouble());
        System.out.print("enter new color: ");
        circle.setColor(input.next());
        System.out.print("enter new filled status: ");
        circle.setFilled(input.nextBoolean());

        System.out.println("\nUpdated Circle:");
        System.out.println(circle.toString());
        System.out.println("new circle area: " + circle.getArea());
        System.out.println("new circle perimeter: " + circle.getPerimeter());
    }//end circle

    //Rectangle Shape:
    public static void testRectangle(Scanner input) {

        Rectangle rectangle;

        System.out.println("\n1. default constructor");
        System.out.println("2. width and length constructor");
        System.out.println("3. full constructor");

        System.out.print("choose constructor: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                rectangle = new Rectangle();
                break;
            case 2:
                System.out.print("enter width: ");
                double width = input.nextDouble();
                System.out.print("enter length: ");
                double length = input.nextDouble();
                rectangle = new Rectangle(width, length);
                break;
            case 3:
                System.out.print("enter width: ");
                double w = input.nextDouble();
                System.out.print("enter length: ");
                double l = input.nextDouble();
                System.out.print("enter color: ");
                String color = input.next();
                System.out.print("filled (true/false): ");
                boolean filled = input.nextBoolean();
                rectangle = new Rectangle( color, filled,w, l);
                break;
            default:
                System.out.println("invalid choice");
                return;
        }

        // getters
        System.out.println("Width: " + rectangle.getWidth());
        System.out.println("Length: " + rectangle.getLength());
        System.out.println("Color: " + rectangle.getColor());
        System.out.println("Filled: " + rectangle.isFilled());
        System.out.println("Rectangle Area: " + rectangle.getArea());
        System.out.println("Rectangle Perimeter: " + rectangle.getPerimeter());
        System.out.println(rectangle.toString());

        // setters
        System.out.print("enter new width: ");
        rectangle.setWidth(input.nextDouble());
        System.out.print("enter new length: ");
        rectangle.setLength(input.nextDouble());
        System.out.print("enter new color: ");
        rectangle.setColor(input.next());
        System.out.print("enter new filled status: ");
        rectangle.setFilled(input.nextBoolean());
        System.out.println("\nUpdated Rectangle:");
        System.out.println(rectangle.toString());
        System.out.println("new rectangle area: " + rectangle.getArea());
        System.out.println("new rectangle perimeter: " + rectangle.getPerimeter());
    }//end Rectangle

    //Square Shape
    public static void testSquar(Scanner input) {
        Squar squar;
        System.out.println("\n1. default constructor");
        System.out.println("2. side constructor");
        System.out.println("3. full constructor");

        System.out.print("choose constructor: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                squar = new Squar();
                break;
            case 2:
                System.out.print("enter side: ");
                double side = input.nextDouble();
                squar = new Squar(side);
                break;
            case 3:
                System.out.print("enter side: ");
                double s = input.nextDouble();
                System.out.print("enter color: ");
                String color = input.next();
                System.out.print("filled (true/false): ");
                boolean filled = input.nextBoolean();
                squar = new Squar(color, filled,s);
                break;
            default:
                System.out.println("invalid choice");
                return;
        }

        // getters
        System.out.println("Side: " + squar.getWidth());
        System.out.println("Color: " + squar.getColor());
        System.out.println("Filled: " + squar.isFilled());

        System.out.println("Square Area: " + squar.getArea());
        System.out.println("Square Perimeter: " + squar.getPerimeter());
        System.out.println(squar.toString());

        // setters
        System.out.print("enter new side: ");
        squar.setWidth(input.nextDouble());
        squar.setLength(squar.getWidth());

        System.out.print("enter new color: ");
        squar.setColor(input.next());

        System.out.print("enter new filled status: ");
        squar.setFilled(input.nextBoolean());

        System.out.println("\nUpdated Square:");
        System.out.println(squar.toString());

        System.out.println("new square side: " + squar.getWidth());
        System.out.println("new square area: " + squar.getArea());
        System.out.println("new square perimeter: " + squar.getPerimeter());
    }//end square
}