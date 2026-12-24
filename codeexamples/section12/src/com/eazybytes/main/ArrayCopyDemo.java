package com.eazybytes.main;

import java.util.Arrays;

//how to copy arrays using loops
public class ArrayCopyDemo {
    public static void main(String[] args) {
        int[] oldArray = {1,2,3,4,5};
        int[] newArray = new int[oldArray.length+5];
        int[] targetArray = new int[oldArray.length+5];
        newArray = copyArrayUsingLoop(oldArray,newArray);
        //much easier way to copy arrays using the arraycopy method
        //source array, source start position, target array, target start position, how many elements to copy
        //using arraycopy you can either fully copy or do a partial copy by palying with the start positions and how many elements to copy
        System.arraycopy(oldArray, 0, targetArray, 0, oldArray.length);

        //another simpler method to copy arrays
        //basically pass the input array you want to copy and specify how many elements you need copied.
        int[] targetArray1 = Arrays.copyOf(oldArray, oldArray.length+5);

        //if you want to copy a range of elements do this from 1st index to 3rd index so values: 2, 3 and 4 are copied
        int[] targetArray2 = Arrays.copyOfRange(oldArray,1,4);

        for(int num: newArray) {
            System.out.println(num);//first 5 elements copied into new array remaining 5 elements are 0
        }
        for(int num: targetArray) {
            System.out.println(num);//first 5 elements copied into new array remaining 5 elements are 0
        }
        for(int num: targetArray1) {
            System.out.println(num);//first 5 elements copied into new array remaining 5 elements are 0
        }
        for(int num: targetArray2) {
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
