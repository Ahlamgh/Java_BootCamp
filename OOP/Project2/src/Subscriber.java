
public class Subscriber extends Passenger {

    public Subscriber(String name, String id, Car reservedCar) {
        super(name, id, reservedCar);
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        double price = car.getRoute().getPrice();
        double cost = price - (price * 0.5);
        completeReservation(car, cost);
    }

    @Override
    public void displayInfo() {
        System.out.println("Type: Subscriber");
        super.displayInfo();
    }
}
