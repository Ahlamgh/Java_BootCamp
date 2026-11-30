import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /* 1 - Write a Java method to find the smallest number among three numbers.
             Test Data: Input the first number: 25, Input the Second number: 37
             Input the third number: 29
           Expected Output: The smallest value is 25.0*/

    public static int smallest(int num1,int num2, int num3){
        if(num1 < num2 && num1<num3)
            return num1;
        else if (num2 < num1 && num2<num3)
            return num1;
        else
            return num3;
    }
    /* 2 - Write a Java method that check if the entered number is negative or positive or zero.
      */
    public static void check(int num){
        if(num > 0)
            System.out.println("the number is positive");
        else if(num < 0)
            System.out.println("the number is negative");
        else
            System.out.println("the number is Zero");
    }
    /* 3 - Write a Java method to check whether a string is a valid password.
            Password rules:
            A password must have at least ten characters. A
            password consists of only letters and digits. A
            password must contain at least two digits.*/

    public static void checkPassword(String password){
        int digit= 0;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                hasSymbol = true;
            }
            if (Character.isDigit(ch)) {
                digit += 1;
            }
        }
        //Printing :
        if(password.length()< 10)
            System.out.println("the password must have at least ten characters");
        if(hasSymbol)
            System.out.println("password consists of only letters and digits");
        if(digit<2)
            System.out.println("password must contain at least two digits");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter the first number: ");
        int num1 = input.nextInt();
        System.out.print("enter the second number: ");
        int num2 = input.nextInt();
        System.out.print("enter the third number: ");
        int num3 = input.nextInt();
        System.out.println("The smallest value is " + smallest(num1,num2,num3));

        //******************************************************************
        /*
            2 - Write a Java method that check if the entered number is negative or positive or zero.
        */
        System.out.print("enter number for checking is positive , negative or Zero : ");
        int num4 = input.nextInt();
        check(num4);
        //******************************************************************
        /*
        3 - Write a Java method to check whether a string is a valid password.
            Password rules:
            A password must have at least ten characters. A
            password consists of only letters and digits. A
            password must contain at least two digits.
        */
        System.out.println("enter password for checkin . \nPassword rules:\n" +
                "A password must have at least ten characters.\n" +
                "A password consists of only letters and digits.\n" +
                "A password must contain at least two digits. \n");
        System.out.println("enter password : ");
        String pass = input.nextLine();
        checkPassword(pass);
        //******************************************************************
    }
}