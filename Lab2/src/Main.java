import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    /* 1)Write a program to find all of the longest word in a given dictionary.
        Example:["cat", "dog", "red", "is", "am" }
        Expected Output: cat", "dog", "red"*/
        String[] words = {"a", "cat", "dog", "red", "is", "am"};
        String longestWord = new String();
        ArrayList<String> longestWordList = new ArrayList<String>();
        int lengthWord = words[0].length();
        for (String w : words) {
            if (w.length() > lengthWord) {
                lengthWord = w.length();
                longestWordList.clear();
                longestWordList.add(w);

            } else if (w.length() == lengthWord) {
                longestWordList.add(w);
            }
        }
        System.out.println(" the longest word is : " + longestWordList);

        //********************************************************************
        /*2. Write a program that displays the number of occurrences of an element in the array.
            original Array: [1,1,1,3,3,5]
            Sample Output:
            3 occurs 2 times
            1 occurs 3 times
            9 occurs 0 time*/
        int []arra={1,1,1,3,3,5};
        System.out.println(" enter the number : ");
        int num1= input.nextInt();
        int count = 0;
        for(int a: arra){
            if(num1 == a)
                count++;
        }
        System.out.println(num1+ " occurs " + count + " times" );

    //**********************************************************************************
    /* 3.Write a program to find the k largest elements in a given array. Elements in the array can be in
        any order.
        Original Array: [1, 4, 17, 7, 25, 3, 100]
        Expected Output: 3 largest elements of the said array are: 100 25 17*/

        int [] arraInt={1, 4, 17, 7, 25, 3, 100};
        ArrayList<Integer> largestNum = new ArrayList<Integer>();
        System.out.print(" enter numbers of largest from 1 to "+ arraInt.length +" : ");
        int k = input.nextInt();
        Arrays.sort(arraInt);
        for(int i= arraInt.length -1 ; i> k;i--){
            largestNum.add(arraInt[i]);
        }
        System.out.print(k+" largest elements of the said array are:"+ largestNum);

    //**********************************************************************************
    /* 4. Create a method to reverse an array of integers. Implement the method without creating a new array.
    Original Array: [5,4,3,2,1]
    Expected Output: Reversed Array: 12345*/
        int [] arra2 = {5,4,3,2,1};
        reverse(arra2);

    //**********************************************************************************
    /* 5. Write a menu driven Java program with following option:
        1. Accept elements of an array 2. Display elements of an array
        3. Search the element within array 4. Sort the array
        5. To Stop the size of the array should be entered by the user.*/

        ArrayList<Integer> arraListInt = new ArrayList<Integer>();
        int option;
        do{
            System.out.print(" enter your option");
            option = input.nextInt();
            switch (option) {
                case 1:
                    System.out.print("how many element you want to insert");
                    int num = input.nextInt();
                    for (int i = 1; i <= num; i++) {
                        System.out.print("enter the " + i + " number : ");
                        arraListInt.add(input.nextInt());
                    }
                    break;
                case 2:
                    if(!arraListInt.isEmpty())
                         System.out.println(" the elemnts of array are : " + arraListInt);
                    else
                        System.out.println("the array is empty");
                    break;
                case 3:
                    System.out.print("enter the number that you want to search : ");
                    int searchNum = input.nextInt();
                    if(!arraListInt.isEmpty()){
                        if (arraListInt.contains(searchNum))
                            System.out.println("the number " + searchNum + " is exist");
                        else
                            System.out.println("the number " + searchNum + " is not exist");
                    } else
                        System.out.println("the array is empty");
                    break;
                case 4:
                     if (!arraListInt.isEmpty()) {
                        arraListInt.sort(null);
                        System.out.println("The sorted array is: " + arraListInt);
                    } else {
                        System.out.println("The array is empty");
                    }
                    break;
                case 5:
                    System.out.print("Exit :) ");
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }while(option != 5);

    //*********************************************************************************
    /*6. Create a method that generates a random number within a given range. Allow the user to
        specify the range and call the method to display random numbers. Hint: use Random class
        Sample Output:
        Enter the minimum value of the range: 10
        Enter the maximum value of the range: 100
        Enter the number of random numbers to generate:5
        Random numbers within the specified range:71 - 98 - 96 -71 -71 */
        /*System.out.print("Enter the minimum value of the range : ");
        int min = input.nextInt();
        System.out.print("Enter the maximum value of the range : ");
        int max = input.nextInt();
        System.out.print("Enter the number of random numbers to generate : ");
        int genNum = input.nextInt();
        randomGenerator(min, max,genNum);*/

    //*********************************************************************************
    /* 7. Write a program that checks the strength of a password.
    Create a method that evaluates a password based on criteria like length,inclusion of special characters
    , and uppercase/lowercase letters.
    - We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase,
        each of which assigns a score based on specific criteria.
    - The totalScore is calculated by adding the scores from these methods.
    - Classify the password as strong (8 or more), moderately strong (5 or more),
        or weak based on the totalScore.
    -The criteria for scoring:
    . Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters(3 points).
    . Special characters: Absence (0 points), Presence (2 points).
    . Uppercase and lowercase letters: Absence of both (0 points), presence of both (3 points).
    */
    /*System.out.print("enter password: ");
    String password = input.nextLine();

    int score = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);

    if (score >= 8)
        System.out.println("Strong password");
    else if (score >= 5)
        System.out.println("Moderately strong password");
    else
        System.out.println("Weak password");*/

    //*************************************************************************************
    /* 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
           Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
        and each subsequent number in the sequence is the sum of the two preceding ones.
        Example: Enter the number of Fibonacci terms to generate: 10
        Expected Output: Fibonacci sequence with 10 terms: 0 1 1 2 3 5 8 13 21 34 */

        System.out.print("Enter the number of Fibonacci terms to generate : ");
        int number = input.nextInt();
        fibonacci(number);

    }
    //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

    public static void reverse(int [] arra){
        int temp =0;
        for(int i =0; i< arra.length/2; i++){
            temp = arra[arra.length-1-i];
            arra[arra.length-1-i] = arra[i];
            arra[i]= temp;
        }
        System.out.println("reversed Array : "+Arrays.toString(arra));
    }
    //************************************************************************************

    public static void randomGenerator(int min, int max, int range){
        Random random = new Random();
        ArrayList<Integer> generatedList = new ArrayList<>();
        if (min < max) {
            for(int i= 0 ;i<range;i++ ){
                generatedList.add(min + random.nextInt(max - min + 1));
            }
            System.out.println("Random numbers within the specified range: " + generatedList);
        }else{
            System.out.println("min must be less than max");
        }

    }

    //*********************************************************************************
    public static int checkLength(String password){
        if (password.length() >= 8)
        return 3;
        else if (password.length() >= 6)
            return 2;
        else
            return 0;
    }

    public static int checkSpecialCharacters(String password){
        if (password.matches(".*[@#$*!].*"))
            return 2;
        else
            return 0;
    }

    public static int checkUpperCaseLowerCase(String password){
        if (!password.equals(password.toUpperCase()) && !password.equals(password.toLowerCase()))
            return 3;
        else
            return 0;
    }
    //**********************************************************************
    public static void fibonacci(int num) {
        long a = 0;
        long b = 1;
        System.out.print("Fibonacci sequence with "+ num+" terms: ");
        for (int i = 0; i < num; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
    }
    //**************************************************************************

}