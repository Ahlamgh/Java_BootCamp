public class Tringle extends Shape{
    private double base;
    private double height;
    private double side;

    public Tringle(double base, double height){
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {

        return (base*height)/2;
    }

    @Override
    public double calculateCircumference() {
        side = (2 * height) / Math.sqrt(3);
        return 3 * side;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }
}
