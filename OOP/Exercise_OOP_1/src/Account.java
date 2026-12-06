public class Account {

    private String id;
    private String name;
    private int balance;

    public Account(){}
    public Account(String id,String name,int balance){
        this.id=id;
        this.name= name;
        this.balance= balance;
    }

    //---------getter&setter------------------------------------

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

    public void setBalance(int balance) {
        this.balance = balance;
    }
    public int getBalance() {
        return balance;
    }
    //------------------------Methods------------------------
    public int credit(int amount) {
        if (amount <= 0) {
            System.out.println("invalid amount");
        } else {
            balance += amount;
        }
        return balance;
    }

    public int debit(int amount) {
        if (amount <= 0) {
            System.out.println("invalid amount");
        } else if (amount > balance) {
            System.out.println("insufficient balance");
        } else {
            balance -= amount;
        }
        return balance;
    }

    public int toTransfer(Account another, int amount) {
        if (amount <= 0) {
            System.out.println("invalid amount");
        } else if (amount > balance) {
            System.out.println("insufficient balance");
        } else {
            this.balance -= amount;
            another.balance += amount;
            System.out.println("transfer successful");
        }
        return this.balance;
    }

    public String toString(){
        String details = " Id : "+id +"\n name :"+name+"\n balance : "+balance;
        return details;
    }
}
