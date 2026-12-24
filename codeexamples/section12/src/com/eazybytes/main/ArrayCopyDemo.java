package com.eazybytes.main;
//how to copy arrays using loops
public class ArrayCopyDemo {
    public static void main(String[] args) {
        int[] oldArray = {1,2,3,4,5};
        int[] newArray = new int[oldArray.length+5];
        newArray = copyArrayUsingLoop(oldArray,newArray);
        for(int num: newArray) {
            System.out.println(num);//first 5 elements copied into new array remaining 5 elements are 0
        }
    }
    //copy old array elements to new array elements
    private static int[] copyArrayUsingLoop(int[] oldArray, int[] newArray) {
        for(int i=0; i<oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }
        return newArray;
    }
}
