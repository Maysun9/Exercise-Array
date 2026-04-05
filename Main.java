package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    static void main() {
// 1 Write a Java program to test if the first and the last element of an array of
//integers are same. The length of the array must be greater than or equal to  2
        int [] numbers = {50, -20, 0, 30, 40, 60 , 10};
if(numbers[0] == numbers[numbers.length-1] ){
System.out.println("the first and the last element are same");
} else {
    System.out.println("The first and the last element are not same");
        }
// 2 Write a Java program to find the numbers greater than the average of the
//numbers of a given array
        int [] orignalArray = {1, 4, 17, 7, 25, 3, 100};
        int sum =0;
        double avg;

        for (int num : orignalArray){
            sum += num;
        }
        avg = sum / orignalArray.length;
        System.out.println("The average : " + avg);
        System.out.print("The numbers in the said array that are greater than the average are: ");
        for (int numOrignal : orignalArray){
            if(numOrignal > avg){
                System.out.println(numOrignal);
            }
        }
// 3 Write a Java program to get the larger value between first and last
//element of an array of integers.
        int [] intArray = {10,15,20,25};
        if(intArray[0] > intArray[intArray.length-1]){
            System.out.println("Larger value between first and last element: "+ intArray[0]);
        } else if (intArray[0] < intArray[intArray.length-1]) {
            System.out.println("Larger value between first and last element: "+ intArray[intArray.length-1]);
        } else {
            System.out.println("The first and last element are equal ");
        }
// 4 Write a Java program to swap the first and last elements of an array and
//     create a new array.
        int [] arrayOr = {20,30,40};
        int [] numberArrNew = new int[arrayOr.length];

        for (int o = 0; o < arrayOr.length; o++){
            numberArrNew[o] = arrayOr[o];
        }

        int value = numberArrNew[0];
        numberArrNew[0] = numberArrNew[numberArrNew.length-1];
        numberArrNew[numberArrNew.length-1] = value;

        System.out.println("New array after swapping "+ Arrays.toString(numberArrNew));

        //5 Write a program that places the odd elements of an array before the
        //           even elements.
        ArrayList<Integer> setNumb = new ArrayList<Integer>(Arrays.asList(2,3,40,1,5,9,4,10,7));
        ArrayList <Integer> arrayOddFirst = new ArrayList<Integer>();

        for (int n = 0; n < setNumb.size(); n++) {
            int numberind = setNumb.get(n);
            if (numberind % 2 == 1) {
                arrayOddFirst.add(numberind);
            }
        }
        for (int ev =0; ev < setNumb.size(); ev++){
            int numbrtIndEv = setNumb.get(ev);
            if (numbrtIndEv % 2 == 0){
                arrayOddFirst.add(numbrtIndEv);
            }
        }
        System.out.println(arrayOddFirst);
// 6  Write a program that test the equality of two array
        int [] firstArray = {2,3,6,6,4};
        int [] secondArray = {2,3,6,6,4};
        boolean isEqual = true;
        if(firstArray.length == secondArray.length){
            for (int q =0; q < firstArray.length; q++){
                if(firstArray[q] != secondArray[q]){
                    isEqual =false;
                    break;
                }
            }
        } else {
            isEqual = false;
            System.out.println("The length of two arrays are not the same");
        }
        if (isEqual == true){
            System.out.println("The two arrays are equal");
        } else {
            System.out.println("The two arrays are Not equal !!");
        }
    }
    }

