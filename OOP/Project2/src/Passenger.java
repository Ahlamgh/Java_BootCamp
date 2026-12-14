public abstract class Passenger {

    private String name;
    private String id;
    private Car reservedCar;
    private double tripCost;

    public Passenger(String name, String id, Car reservedCar) {
        this.name = name;
        this.id = id;
        this.reservedCar = reservedCar;
    }

    public abstract void reserveCar(Car car) throws Exception;

    protected void completeReservation(Car car, double cost) throws Exception {
        if (car.getMaxCapacity() <= 0) {
            throw new Exception("Car is full");
        }
        reservedCar = car;
        tripCost = cost;
        car.setMaxCapacity(car.getMaxCapacity() - 1);
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);

        if (reservedCar != null) {
            System.out.println("Car code: " + reservedCar.getCode());
            System.out.println("Route price: " + reservedCar.getRoute().getPrice());
            System.out.println("Trip cost: " + tripCost);
        } else {
            System.out.println("No reservation");
        }
    }
}