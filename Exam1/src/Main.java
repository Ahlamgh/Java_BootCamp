import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*1)Write a Java program that accept three numbers from the user and print the largest number.*/

        System.out.print("enter the first number : ");
        int num1 = input.nextInt();
        System.out.print("enter the second number : ");
        int num2 = input.nextInt();
        System.out.print("enter the third number : ");
        int num3 = input.nextInt();
        if(num1 > num2 && num1 > num3)
            System.out.print("the largest number : " + num1);
        else if (num2 > num1 && num2 > num3)
            System.out.print("the largest number : " + num2);
        else
            System.out.print("the largest number : " + num3);

        //**********************************************************
        /*2)Write a Java program that accept a String and a number from the user,
        then print the character at the given index( the number) .*/

        System.out.print("please enter the string :");
        String sent = input.nextLine();
        System.out.print("please enter the number from 0 to "+ (sent.length()-1)+" :");
        int numIndex = input.nextInt();
        if(numIndex <= (sent.length()-1) &&  numIndex >= 0)
            System.out.print("the char of this index is : "+sent.charAt(numIndex));
        else
            System.out.print("invalid number");

        //************************************************************
        /*3)Write a Java program that allows the user to enter numbers repeatedly until they choose to stop,
         then displays the total sum of all entered numbers.*/

        System.out.print("please enter a number,if you want to stop enter -1 :");
        int number = input.nextInt();
        int sum= 0;
        while(number != -1){
            sum += number;
            System.out.print("please enter a number,if you want to stop enter -1 :");
            number = input.nextInt();
        }

        System.out.print("the sum of the total entered number is : "+ sum);

        //*****************************************************************
        /*4)Write a Java program to determine whether each number in
            a given array is positive or negative.
         */
        int [] arrNum = {10, -21 , 30, 31, -25};
        for(int a : arrNum){
            if(a>= 0)
                System.out.println(a +" is a positive number");
            else
                System.out.println(a +" is a negative number");
        }

        //******************************************************************
        /*5)Write a Java program to find the shortest word in a given array of strings */

        String [] words ={"Tuwaiq", "Bootcamp", "Student","JAVA"};
        String shortWord = new String();
        int lengthWord = words[0].length();
        for(String w : words){
            if(w.length() < lengthWord ){
                lengthWord = w.length();
                shortWord= w;
            }
        }
        System.out.println(" the shortest word is : " + shortWord);
    }
}