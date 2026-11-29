import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /* 1.Write a Java program to test if the first and the last element of an array of
            integers are same. The length of the array must be greater than or equal to
            2 Test Data:
            array = 50, -20, 0, 30, 40, 60, 10

            Sample Output: false */

        int []numbers1 ={50, -20, 0, 30, 40, 60, 10};
        if((numbers1.length >= 2) )
            System.out.println("Sample Output: "+ (numbers1[0]==numbers1[numbers1.length-1]));
        else
            System.out.println(" array length is < 2");

        //******************************************************
        /* 2.Write a Java program to find the numbers greater than the average of the
            numbers of a given array.
            Original Array: [1, 4, 17, 7, 25, 3, 100]
            Expected Output:
            The average of the said array is: 22.0 The numbers in the said array that are
            greater than the average are: 25 100
        */
        int [] numbers2={1, 4, 17, 7, 25, 3, 100};
        int sum = 0;
        ArrayList<Integer> greaterAvrg = new ArrayList<Integer>();
        for(int i : numbers2){
            sum += i;
        }
        double average = (double) sum / numbers2.length ;
        for(int num : numbers2)
            if(num > average)
                greaterAvrg.add(num);
        System.out.printf("The average of the said array is: %.2f%n", average);
        System.out.println("The numbers in the said array that are greater than the average are:"+greaterAvrg);

        //*******************************************************
        /* 3.Write a Java program to get the larger value between first and last element of an array of integers.
            Original Array: [20, 30, 40]
            Sample Output:
            Larger value between first and last element: 40*/

        int [] numbers3 ={20, 30, 40};
        if(numbers3[0]>numbers3[numbers3.length-1])
            System.out.println("Larger value between first and last element: "+numbers3[0]);
        else
            System.out.println("Larger value between first and last element: "+numbers3[numbers3.length-1]);

        //******************************************************
        /* 4.Write a Java program to swap the first and last elements of an array and create a new array.
        Original Array: [20, 30, 40]
        Sample Output: New array after swapping the first and last elements: [40, 30, 20]*/

        int [] orginalArr= {20, 30, 40};
        int [] swapArr = orginalArr.clone();
        swapArr[0] = orginalArr[orginalArr.length -1];
        swapArr[swapArr.length-1] = orginalArr[0];
        System.out.println("Sample Output: New array after swapping the first and last elements: "+ Arrays.toString(swapArr));

        //*********************************************************
        /* 5. Write a program that places the odd elements of an array before the even elements.
            Original Array:[2,3,40,1,5,9,4,10,7]
            Sample Output:[3,1,5,9,7,2,40,4,10]*/

       int [] numbers5 = {2,3,40,1,5,9,4,10,7};
        ArrayList<Integer> odd = new ArrayList<Integer>();
        ArrayList<Integer> even = new ArrayList<Integer>();

        for( int num : numbers5){
            if( num %2 !=0)
                odd.add(num);
            else
                even.add(num);
        }
        odd.addAll(even);
        System.out.println("Sample Output: "+odd);

        //*****************************************************
        /* 6. Write a program that test the equality of two arrays.
                [2,3,6,6,4] [2,3,6,6,4]
            Sample Output: true */
        int [] firstArr={2,3,6,6,4};
        int [] secondArr={2,3,6,6,4};
        System.out.println("Sample Output: "+ Arrays.equals(firstArr,secondArr));


        //*******************************************************



    }
}