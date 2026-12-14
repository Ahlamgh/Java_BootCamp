public class NonSubscriber extends Passenger{

    private boolean coupon;

    public NonSubscriber(String name, String id,Car car,boolean coupon) {
        super(name, id, car);
        this.coupon = coupon;
    }


    @Override
    public void reserveCar(Car car) throws Exception {
        double price = car.getRoute().getPrice();
        double cost;
        if(coupon){
            cost = price - (price * 0.1);
        }else{
            cost = price;
        }
        completeReservation(car,cost);
    }

    @Override
    public void displayInfo() {

        if(coupon)
            System.out.println("Type: Non-Subscriber with coupon");
        else
            System.out.println("Type: Non-Subscriber without coupon");
        super.displayInfo();
    }
}
