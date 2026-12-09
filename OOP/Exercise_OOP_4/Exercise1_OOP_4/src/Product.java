public abstract class Product {
    private String name;
    private double price;


    public Product(){
        this.name="";
        this.price = 0.0;
    }
    public Product(String name,double price){
        this.name=name;
        this.price = price;
    }

    public abstract double getDiscount();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(!name.isEmpty() && !name.equals("") )
            this.name = name;
        else
            System.out.print("name must be not empty");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
        else
           System.out.print("price must be >0");
    }
}
