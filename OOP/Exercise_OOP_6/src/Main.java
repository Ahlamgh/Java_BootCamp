import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Vehicle> rentedVehicle = new ArrayList<>();
        Vehicle vehicle = null;
        int option;
        try {
            do {
                System.out.println("\nWelcome To Vehicle Rental System");
                System.out.println("1- Rent a Car");
                System.out.println("2- Rent a Bike");
                System.out.println("3- Rent a Truck");
                System.out.println("4- View Rented Vehicles");
                System.out.println("5- Exit");
                System.out.print("Enter your choice:");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        vehicle = addCar(input);
                        rentedVehicle.add(vehicle);
                        vehicle.displayDetails();
                        break;
                    case 2:
                        vehicle = addBike(input);
                        rentedVehicle.add(vehicle);
                        vehicle.displayDetails();
                        break;
                    case 3:
                        vehicle = addTruck(input);
                        rentedVehicle.add(vehicle);
                        vehicle.displayDetails();
                        break;
                    case 4:
                        displayVehicles(rentedVehicle);
                        break;
                    case 5:
                        System.out.println("Thank you for using the Vehicle Rental System!");
                        break;
                    default:
                        System.out.println("invalid option");
                        break;
                }
            } while (option != 5);
        }catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }//end Main

    public static Vehicle addCar( Scanner input) throws Exception{

        System.out.print("Enter car model:");
        String model = input.nextLine();
        input.next();
        System.out.print("Enter days rental:");
        int days = input.nextInt();
        if (days <= 0)
            throw new Exception("days should be >0");
        return new Car(model, days);
    }//car

    public static Vehicle addBike( Scanner input)throws Exception{
        System.out.print("Enter Bike Brand: ");
        String brand =input.nextLine();
        input.next();
        System.out.print("Enter hours rental: ");
        double hours = input.nextDouble();
        if(hours  <= 0)
            throw new Exception("hours should be >0");
        return new Bike(brand,hours);

    }//Bike

    public static Vehicle addTruck( Scanner input) throws Exception{
        System.out.print("Enter Truck Type: ");
        String type =input.nextLine();
        input.next();
        System.out.print("Enter Week rental:");
        int weeks= input.nextInt();
        if(weeks <= 0)
            throw new Exception("week should be >0");
        return new Truck(type,weeks);

    }//Bike

    public static void displayVehicles( ArrayList<Vehicle> rentedVehicle){
        if(rentedVehicle.isEmpty()){
            System.out.print("No Vehicle Rent yet !");
            return;
        }
        for( Vehicle v : rentedVehicle){
            v.displayDetails();
        }

    }

}