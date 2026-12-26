package com.eazybytes.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderSumDemo {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);
        System.out.println("please enter first numeric value");
        String input1 = bf.readLine();
        System.out.println("please enter second numeric value");
        String input2 = bf.readLine();
        int num1 = Integer.parseInt(input1);
        int num2 = Integer.parseInt(input2);
        System.out.println(num1+num2);
        bf.close();
    }
}
