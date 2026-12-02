import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        /*
        1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
        two numbers , takes two numbers as input
        */
        try{
            System.out.print("enter a number1: ");
            double num1 = input.nextDouble();
            System.out.print("enter a number2: ");
            double num2 = input.nextDouble();
            if(num2 == 0)
                throw new Exception("number2 must be not 0");
            System.out.print("num1 + num2 = ");
            System.out.println(num1 + num2);
            System.out.print("num1 - num2 = ");
            System.out.println(num1 - num2);
            System.out.print("num1 * num2 = ");
            System.out.println(num1 * num2);
            System.out.print("num1 / num2 = ");
            System.out.println(num1 / num2);
            System.out.print("num1 % num2 = ");
            System.out.println(num1 % num2);
        }catch (InputMismatchException e) {
            System.out.println("should be numbers");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //***************************************************************
           /* Write a Java program that takes a number as input and prints its multiplication t
        able up to 10. */
        //check input >0 && digit

        System.out.print("enter your number : ");
            try{
                int num3= input.nextInt();
                if(num3 <= 0)
                    throw new Exception("number should be >0");
                for(int i =1; i<= 10; i++){
                    System.out.println(i+" * "+num3+" = "+(i*num3));
                }
            }catch (InputMismatchException e) {
                System.out.println("should be numbers");
            } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //***************************************************************
        /*
        3. Write a Java program to print the area and perimeter of a circle.
        */
        //check input >0 && digit:
        try{
            System.out.print("enter a radius of circle : ");
            double radius = input.nextDouble();
            if (radius <= 0)
                throw new Exception("Radius should be >0");
            double perimeter = 2 * Math.PI * radius;
            double area = Math.PI * radius * radius;
            System.out.println("Perimeter is = " + perimeter);
            System.out.println("Area is = " + area);
        }catch (InputMismatchException e) {
            System.out.print("should be numbers");
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************
        /* 4. Java program to find out the average of a set of integers */
        //check input >0 && digit && /0

        try {
            System.out.print("Enter the count of numbers: ");
            int count = input.nextInt();
            if(count <= 0)
                throw new Exception("number should be >0");
            int sum = 0;
            for (int i = 0; i < count; i++) {
                System.out.print("Enter an integer:");
                int numIn = input.nextInt();
                sum += numIn;
            }
            double average1 = (double) sum / count;
            System.out.print("The average is:" + average1);
        }catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************
        /* 5. Write a Java program that accepts three integers as input, adds the first two integers
        together, and then determines whether the sum is equal to the third integer. */
        //digit & Integer

        try{
            System.out.print("Enter the first number: ");
            int first = input.nextInt();
            System.out.print("Enter the second number: ");
            int second = input.nextInt();
            System.out.print("Enter the third number: ");
            int third = input.nextInt();

            if((first+second) == third){
                System.out.print("The result is: true ");
            }else{
                System.out.print("The result is: false ");
            }
        }catch (InputMismatchException e) {
            System.out.print("should be Integer numbers");
        }

        //***************************************************************
        /* 6. Write a Java program to reverse a word. */
        // not null or ""

        try {
            System.out.print("please enter a word: ");
            String word = input.nextLine();
            if (word.trim().isEmpty())
                throw new Exception("Input cannot be empty");
            StringBuilder sb = new StringBuilder(word);
            System.out.println("Reverse word: " +sb.reverse());
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************
        /* 7 - Java program to check whether the given number is even or odd */
        //digit and integer

        try {
            System.out.print("Enter a number: ");
            int num4 = input.nextInt();
            if(num4 % 2 ==0)
                System.out.println("The number is Even");
            else
                System.out.println("The number is Odd ");
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************
        /*8 - Java program to convert the temperature in Centigrade to Fahrenheit  */
        // digit

        try {
            System.out.print("Enter temperature in Celsius is: ");
            double celsius = input.nextDouble();
            double fahrenheit = (celsius * 9.0 / 5.0) + 32;
            System.out.print("Enter temperature in Fahrenheit is: "+ fahrenheit);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************
        /* 9.Write a Java program that takes a string and a number from the user,then prints the
        character in the given index. */
        //check digit && and with boundries

        try {
            System.out.print("Enter a string: ");
            String sent = input.nextLine();
            if (sent.trim().isEmpty())
                throw new Exception("Input cannot be empty");
            System.out.print("Enter a number from 0 to "+(sent.length()-1) +" : ");
            int inde = input.nextInt();
            System.out.print("The character is: "+ sent .charAt(inde));
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        } catch (IndexOutOfBoundsException e) {
            System.out.print("Index is out of range");
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************
        /* 10. Write a Java program to print the area and perimeter of a rectangle. */
        // check digit

       try {
            System.out.print("enter a Width of rectangle : ");
            double width= input.nextDouble();
            System.out.print("enter a Height of rectangle : ");
            double height= input.nextDouble();
            if (width <= 0 || height <= 0)
                throw new Exception("Width and height should be >0");
            double perimeterRec = 2 * (width + height);
            double areaRec = width * height;
            System.out.println("Perimeter is = " + perimeterRec);
            System.out.println("Area is = " + areaRec);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************
        /* 11. Write a Java program to compare two numbers*/
        //digit

        try {
            System.out.print("Input first integer:");
            int firstNum = input.nextInt();
            System.out.print("Input second integer:");
            int secondNum = input.nextInt();

            if(firstNum == secondNum)
                System.out.println(firstNum+ " == "+secondNum);
            else
                System.out.println(firstNum+ " != "+secondNum);

            if(firstNum > secondNum)
                System.out.println(firstNum+ " > "+secondNum);
            else
                System.out.println(firstNum+ " <= "+secondNum);

            if(firstNum < secondNum)
                System.out.println(firstNum+ " < "+secondNum);
            else
                System.out.println(firstNum+ " >= "+secondNum);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************
        /* 12. Write a Java program to convert seconds to hours, minutes and seconds. */

        try {
            System.out.print("Input seconds: ");
            int seconds = input.nextInt();
            if (seconds < 0)
                throw new Exception("Seconds cannot be negative");

            // convert sec to hrs then account the remaining
            int hrs = seconds / 3600;
            int restSec= seconds % 3600;
            // sec/60 == min and the remaining is sec
            int mins= restSec/ 60;
            int sec= restSec % 60;
            System.out.print(hrs+" : "+mins+" : "+sec);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

        //***************************************************************

        /* 13. Write a Java program that accepts four integers from the user and prints equal if all
        four are equal, and not equal otherwise.*/

        try {
            System.out.print("Input first number:");
            int number1= input.nextInt();
            System.out.print("Input second number:");
            int number2= input.nextInt();
            System.out.print("Input third number:");
            int number3 = input.nextInt();
            System.out.print("Input  fourth number:");
            int number4 = input.nextInt();

            if(number1 == number2 && number1==number3 && number1== number4)
                System.out.print("Numbers are equal! ");
            else
                System.out.print("Numbers are not equal! ");
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************

        /* 14. Write a Java program that reads an integer and check whether it is negative, zero, or
        positive.*/
        //digit

        try {
            System.out.print("Input a number:");
            int numberCheck= input.nextInt();
            if(numberCheck == 0)
                System.out.println("number is Zero");
            else if(numberCheck > 0)
                System.out.println("number is positive");
            else
                System.out.println("number is negative");
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************

        /* 15.Write a program to enter the numbers till the user wants and at the end it
        should display the count of positive, negative and zeros entered (End loop use -1 ,(End loop use -1 ,
        Don’t count -1). */

        try {
            System.out.print("Input a number to continue or -1 to exit:");
            int numCheck=  input.nextInt();
            int zer =0;
            int pos=0;
            int neg = 0;
            while(numCheck != -1){
                if(numCheck == 0)
                    zer +=1;
                else if(numCheck > 0)
                    pos +=1;
                else
                    neg +=1;
                System.out.print("Input a number to continue or -1 to exit:");
                numCheck=  input.nextInt();
            }
            System.out.println("count of zero: "+zer);
            System.out.println("count of positive: "+pos);
            System.out.println("count of negative: "+neg);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************
        /* 16 - Write a program that prompts the user to input an integer and then outputs the
        number with the digits reversed. */

        try {
            System.out.print("Enter an integer : ");
            int numToRes = input.nextInt();
            String numToStr = String.valueOf(numToRes);
            String reversed="";
            for(int i = numToStr.length()-1; i>=0 ; i--){
                reversed +=  numToStr.charAt(i);
            }
            System.out.print("Reversed number: " + reversed);
        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }

        //***************************************************************

        /* 17 - Write a program to enter the numbers till the user wants and at the end the
        program should display the largest and smallest numbers entered. */

        try{
            System.out.print("Enter a number: ");
            int num5 = input.nextInt();
            int largest = num5;
            int smallest = num5;
            String stop;
            while (true) {
                try {
                    System.out.print("do you want to continue? (yes/no): ");
                    stop = input.next();

                    if (!stop.equalsIgnoreCase("yes") && !stop.equalsIgnoreCase("no"))
                        throw new Exception("Please enter yes or no");

                    break;

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            while (stop.equalsIgnoreCase("yes")) {
                System.out.print("Enter a number: ");
                num5 = input.nextInt();

                if (num5 > largest)
                    largest = num5;
                else if (num5 < smallest)
                    smallest = num5;

                while (true) {
                    try {
                        System.out.print("do you want to continue? (yes/no): ");
                        stop = input.next();

                        if (!stop.equalsIgnoreCase("yes") && !stop.equalsIgnoreCase("no"))
                            throw new Exception("Please enter yes or no");

                        break;

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }
            }

            System.out.println("The largest number: " + largest);
            System.out.println("The smallest number: " + smallest);

        } catch (InputMismatchException e) {
            System.out.print("should be numbers");
        }
        //***************************************************************
        /* 18 - Determine and print the number of times the character ‘a’ appears in the input
        entered by the user. */

        try {
            System.out.print("Enter String : ");
            String str = input.nextLine();
            if (str.trim().isEmpty())
                throw new Exception("Input cannot be empty");
            int countChar=0;
            String cleanStr = str.replaceAll("(?U)\\s+", "");

            for(int i=0 ; i < cleanStr.length(); i++){
                if(cleanStr.replaceAll("\\s+", "").toLowerCase().charAt(i)=='a')
                    countChar += 1;
            }

            System.out.println("The number of times the character ‘a’ appears = "+ countChar);
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }

    }
}