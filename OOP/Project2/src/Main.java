import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        //add 2 routes:
        Route route1 = new Route("Riyadh","Khobar",200);
        Route route2 = new Route("Riyadh","Jeddah",350);
        //add 2 cars :
        Car car1 = new Car("RK1",route1,0);
        Car car2 = new Car("RJ2",route2,10);

        //List of passengers(polymorphism):
        ArrayList<Passenger> passengers = new ArrayList<>();
        Passenger passenger = null;
        while(true){
        try {

            do {
                System.out.println("\nWelcome To Car Pooling System");
                System.out.println("1- Reservation : ");
                System.out.println("2- print Passengers Info: ");
                System.out.println("3- Cars capacity remaining : ");
                System.out.println("4- Exit ");
                System.out.print("Please enter your option: ");
                option = input.nextInt();
                input.nextLine();
                switch (option) {
                    case 1:
                        System.out.println("Cars available:");
                        System.out.println("1- select car from Riyadh to Khobar: ");
                        System.out.println("2- select car from Riyadh to Jeddah : ");
                        System.out.print("which car you want to reserve :");
                        int choice = input.nextInt();
                        input.nextLine();
                        if (choice == 1) {
                            passenger = addPassenger(input, car1);
                            passenger.reserveCar(car1);
                        } else {
                            passenger = addPassenger(input, car2);
                            passenger.reserveCar(car2);
                        }
                        passenger.displayInfo();
                        passengers.add(passenger);
                        break;
                    case 2:
                        displayPassengers(passengers);
                        break;
                    case 3:
                        System.out.println("Car from Riyadh to Khobar capacity remaining: "+car1.getMaxCapacity());
                        System.out.println("Car from Riyadh to Jeddah capacity remaining: "+car2.getMaxCapacity());
                        break;
                }

            } while (option != 4);
        } catch (InputMismatchException e){
            System.out.println(e.getMessage());
            input.next();
        }catch (Exception e) {
            System.out.println(e.getMessage());
            input.next();
        }

    }
    }//main

    public static Passenger addPassenger(Scanner input, Car car){
        System.out.print("Are you Subscriber (yes/no): ");
        String isSubscriber = input.nextLine();
        System.out.print("Please enter your name: ");
        String name = input.nextLine();
        System.out.print("Please enter your ID: ");
        String id = input.nextLine();

        if(isSubscriber.toLowerCase().equals("yes")) {
            return new Subscriber(name, id, car);
        }else {
            System.out.print("Do you have coupon (yes/no): ");
            String coupon = input.nextLine().toLowerCase();
            if(coupon.equals("yes"))
                return new NonSubscriber(name, id,car,true);
            else
                return new NonSubscriber(name, id,car,false);
        }

    }//add

    public static void displayPassengers(ArrayList<Passenger>passengers){
        if(passengers.isEmpty()){
            System.out.println("There are no passengers yet !");
            return;
        }
        for(Passenger pass: passengers){
            pass.displayInfo();
        }
    }//end dispaly
}