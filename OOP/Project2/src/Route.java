public class Route {

    private String pickupAddress;
    private String destination;
    private double price;

    public Route(String pickupAddress, String destination, double price) {
        this.pickupAddress= pickupAddress;
        this.destination = destination;
        this.price = price;
    }


    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
