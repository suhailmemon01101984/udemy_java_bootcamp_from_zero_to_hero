package com.eazybytes.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderDemo {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);
        System.out.println("please enter value");
        //int num = bf.read(); //num will store ascii rep of input.
        String input = bf.readLine();//input will store actual value. readline always give output in string format
        System.out.println(input); //prints value inside input
        bf.close(); //closes connection with console once program is done.
    }
}
