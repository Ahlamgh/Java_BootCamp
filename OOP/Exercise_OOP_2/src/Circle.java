public class Circle extends Shape{

    private double radius;
    //Constrc:
    public Circle(){
       radius = 1.0;
    }
    public Circle(double radius){
        this.radius = radius;
    }
    public Circle(String color,boolean filled,double radius){
        super(color,filled);
        this.radius = radius;
    }
    //---------------Methods-----------
    public double getArea(){
        return Math.PI * (radius*radius);
    }
    public double getPerimeter(){
        return (2*Math.PI *radius);
    }
    //--------------getter&setter-----------------------
    public String toString(){
        String output = "A Circle with radius "+radius+" , which is subclass of "+
                super.toString();
        return output;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
}
