public class Rectangle extends Shape {
    private double width;
    private double length;

    public Rectangle(){
        width = 1.0;
        length = 1.0;
    }
    public Rectangle(double width,double length){
        this.width = width;
        this.length = length ;
    }
    public Rectangle(String color,boolean filled,double width,double length){
        super(color,filled);
        this.width = width;
        this.length = length ;
    }

    //---------------Methods-----------
    public double getArea(){
        return (width*length);
    }
    public double getPerimeter(){
        return (2*(width+length));
    }
    //--------------getter&setter-----------------------
    public String toString(){
        String output = "A Rectangle with width = "+width+" and length = "+length+", which is subclass of "+
                super.toString();
        return output;
    }

    public void setWidth(double width) {
        this.width = width;
    }
    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        this.length = length;
    }
    public double getLength() {
        return length;
    }
}
