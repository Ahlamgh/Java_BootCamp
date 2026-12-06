public class Employee {
    private String id;
    private String name;
    private int salary;

    public Employee(){}
    public Employee(String id,String name,int salary){
        this.id= id;
        this.name = name;
        this.salary = salary;
    }
    //********************getter&setter**********************


    public void setId(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    public int getSalary() {
        return salary;
    }
    //***********************methods************************

    public String toString(){
        String details= " Id :"+id+"\n name : "+name+"\n salary"+salary;
        return details;
    }

    public int getAnnualSalary(){
        return (12*salary);
    }

    public int raisedSalary(int percent) {
        if (percent > 0) {
            salary += (salary * percent) / 100;
        }
        return salary;
    }

}
