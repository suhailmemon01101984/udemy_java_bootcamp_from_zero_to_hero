package com.eazybytes.input;

import java.io.IOException;

public class JavaBasicInputDemo {
    public static void main(String[] args) throws IOException {
        System.out.println("please enter a value");
        int num = System.in.read(); //num is actually storing the ascii representation of the number you inputted. so if you input 5, then num will store 53. 53 is the ascii represenation of 5
        System.out.println(num);
    }
}
