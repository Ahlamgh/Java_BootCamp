public class Squar extends Rectangle{

    public Squar(){
        super();
    }
    public Squar(double side){
        super(side,side);
    }
    public Squar(String color,boolean filled,double side){
        super(color,filled,side,side);
    }

    @Override
    public String toString(){
        return "A Squar with side = "+super.getWidth()+" , which is subclass of "+super.toString();
    }

}
