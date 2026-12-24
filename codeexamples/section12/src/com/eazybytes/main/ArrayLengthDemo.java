package com.eazybytes.main;

public class ArrayLengthDemo {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        String[] names = {"Madan", "John", "Lucy"};
        int[] mobileNumbers = new int[116];
        System.out.println(nums.length);
        System.out.println(names.length);
        System.out.println(mobileNumbers.length); // if you hover over length you will find that length is actually an instance variable of type FINAL. which means you can't change it once it's value is set
        //double[] prices = new double[Integer.MAX_VALUE+1]; //array size exception. you can't have an array witb length > than maximum value an integer can store because lenght is after all an integer variable
        //double[] prices = new double[-123]; //negative numbers not allowed
        //empty arrays
        char[] grades = new char[0];
        int[] emptyArray = {};
        System.out.println(grades.length);//0
        System.out.println(emptyArray.length);//0
        System.out.println(names);
    }
}
