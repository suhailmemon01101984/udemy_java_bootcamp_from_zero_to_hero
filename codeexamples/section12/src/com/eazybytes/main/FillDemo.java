package com.eazybytes.main;

import java.util.Arrays;

public class FillDemo {
    public static void main(String[] args) {
        int[] scores = new int[10];
        System.out.println(Arrays.toString(scores));
        Arrays.fill(scores,10);
        System.out.println(Arrays.toString(scores));
        Arrays.setAll(scores, i->i);//lamda expression that says store the index as the element value. so if index is 0 then store 0, etc
        System.out.println(Arrays.toString(scores));
        Arrays.setAll(scores, i->10); //lamda expression that says store 10 in each element value scores[i] where i is the index of the array
        System.out.println(Arrays.toString(scores));
    }
}
