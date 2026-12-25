package com.eazybytes.main;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SearchDemo {
    public static void main(String[] args) {
        int[] num = {36,9,42,18,73};
        Arrays.sort(num); //element 9 comes at index 0 after the array is sorted.
        int index = Arrays.binarySearch(num, 9);
        System.out.println(index); //prints 0
        int index1 = Arrays.binarySearch(num, 999);
        System.out.println(index1); //-6 why? 999 is not present in the array but if it was it would have been at the 5th index. formula is -(insertionpoint)-1 so -5 -1 = -6
    }
}
