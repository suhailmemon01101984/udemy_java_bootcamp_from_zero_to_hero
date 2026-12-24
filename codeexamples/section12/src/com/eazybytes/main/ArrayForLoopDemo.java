package com.eazybytes.main;

public class ArrayForLoopDemo {
    public static void main(String[] args) {
        int[] mobileNumbers = new int[116];
        for(int i=0; i<116; i++) {
            System.out.println("Index: " + i + " Element: " + mobileNumbers[i]); //prints default value 0
        }

        String[] names = new String[3];
        for(int i=0; i<3; i++) {
            System.out.println("Index: " + i + " Element: " + names[i]); //prints null as default value
        }
        //for each loop below. simpler version of above to iterate over elements of an array
        for(String name : names) {
            System.out.println(name);
        }
    }
}
