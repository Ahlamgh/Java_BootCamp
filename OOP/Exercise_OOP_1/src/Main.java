import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //*******************Account*************************
        Account firstAccount= new Account("123","Ahlam",5000);
        Account secondAccount= new Account();
        secondAccount.setId("453");
        secondAccount.setName("Reema");
        secondAccount.setBalance(0);
        Account thirdAccount= new Account("456","Sara",6000);

        System.out.println("Accounts details");
        System.out.println(firstAccount.toString());
        System.out.println("****************************************");
        System.out.println(secondAccount.toString());
        System.out.println("****************************************");
        System.out.println(thirdAccount.toString());
        System.out.println("****************************************");
        //***************************************************
        // first account operations
        accountOperations(firstAccount, secondAccount, thirdAccount, input);
        // second account operations
        accountOperations(secondAccount, firstAccount, thirdAccount, input);
        // third account operations
        accountOperations(thirdAccount, firstAccount, secondAccount, input);

        // final account details
        System.out.println("\nFinal Accounts Details");
        System.out.println(firstAccount.toString());
        System.out.println("****************************************");
        System.out.println(secondAccount.toString());
        System.out.println("****************************************");
        System.out.println(thirdAccount.toString());
        System.out.println("****************************************");

        //====================================================================================================
        //____________________________Employee-----------------------------------------------------------
        Employee emp1 = new Employee("111","Khalid",12000);
        Employee emp2 = new Employee("222","Ali",10000);
        Employee emp3 = new Employee();

        emp3.setId("333");
        emp3.setName("Nasser");
        emp3.setSalary(18000);

        employeeOperations(emp1, input);
        employeeOperations(emp2, input);
        employeeOperations(emp3, input);

    }// end main
    //******************************AccountsOperations*************************************************
    public static void accountOperations(Account account, Account another1,
                                         Account another2, Scanner input) {
        int option;
        int amount;
        do {
            System.out.println("\nWelcome " + account.getName());
            System.out.println("1- Credit");
            System.out.println("2- Debit");
            System.out.println("3- Transfer");
            System.out.println("4- Display account details");
            System.out.println("5- Exit");

            System.out.print("enter your option: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.print("enter credit amount: ");
                    amount = input.nextInt();
                    account.credit(amount);
                    break;
                case 2:
                    System.out.print("enter debit amount: ");
                    amount = input.nextInt();
                    account.debit(amount);
                    break;
                case 3:
                    System.out.println("select account to transfer to:");
                    System.out.println("1. " + another1.getName());
                    System.out.println("2. " + another2.getName());
                    int choice = input.nextInt();
                    if (choice == 1 || choice == 2) {
                        System.out.print("enter transfer amount: ");
                        amount = input.nextInt();

                        if (choice == 1)
                            account.toTransfer(another1, amount);
                        else
                            account.toTransfer(another2, amount);

                    } else {
                        System.out.println("invalid account.");
                    }
                    break;
                case 4:
                    System.out.println(account.toString());
                    break;
                case 5:
                    System.out.println("goodBye");
                    break;
                default:
                    System.out.println("invalid option");
            }
            System.out.println("current balance: " + account.getBalance());
        } while (option != 5);
    }

    //***************EmployeesOperations****************************************************

    public static void employeeOperations(Employee emp, Scanner input) {
        System.out.println("employee details");
        System.out.println("-----------------------------------------");
        System.out.println(emp.toString());
        System.out.println("annual salary: " + emp.getAnnualSalary());
        System.out.println("-----------------------------------------");
        System.out.print("do you want to raise the salary? (yes/no): ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("yes")) {
            System.out.print("enter the percentage: ");
            int percentage = input.nextInt();
            if (percentage > 0) {
                System.out.println("new monthly salary: " + emp.raisedSalary(percentage));
                System.out.println("new annual salary: " + emp.getAnnualSalary());
            } else {
                System.out.println("invalid percentage");
            }
        } else if (answer.equalsIgnoreCase("no")) {
            System.out.println("salary unchanged");
        } else {
            System.out.println("invalid option");
        }
        System.out.println("*******************************");
    }
}