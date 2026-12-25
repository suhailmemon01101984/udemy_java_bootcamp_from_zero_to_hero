package com.eazybytes.main;

import java.util.Arrays;
import java.util.Random;

public class SortDemo {
    public static void main(String[] args) {
        int[] smallArray = {12,52,93,12,11};
        Arrays.sort(smallArray);
        System.out.println(Arrays.toString(smallArray));
        Random random = new Random();

        int[] largerArray = new int[10000];
        for(int i=0; i<largerArray.length; i++) {
            largerArray[i] = random.nextInt(1000000);
        }
        System.out.println(Arrays.toString(largerArray));
        Arrays.parallelSort(largerArray);
        System.out.println(Arrays.toString(largerArray));//sorted array. use parallel sort when you need to sort through large number of array elements. much faster than regular sort
    }
}
