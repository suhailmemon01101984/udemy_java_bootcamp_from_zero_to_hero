package com.eazybytes.main;

import com.eazybytes.model.Person;

public class ArrayBasics {
    public static void main(String[] args) {
        int[] mobileNumbers = new int[5];//array of int that can store 5 elements of int datatype. by default all 5 elements will be 0
        mobileNumbers[4] = 1234;
        System.out.println(mobileNumbers[0]);
        int[] nums = {1,2,3,4,5,6,7,8,9,10}; //declare a variable nums for array, initialize the array with predefined values, make the length of the array as 10. all this in one statement
        int mobileNums[];
        int []mobileNums1;

        double[] prices;
        char[] grades;
        String[] names;
        int length = 100;
        Person[] persons = new Person[length*2]; //array of class objects capable to store 200 person objects
    }
}
