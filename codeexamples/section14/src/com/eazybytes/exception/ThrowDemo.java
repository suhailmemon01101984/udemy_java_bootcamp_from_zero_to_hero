package com.eazybytes.exception;

import java.util.Scanner;

public class ThrowDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter numerator");
        String num1 = sc.next();
        System.out.println("please enter denominator");
        String num2 = sc.next();
        Division division = new Division();
        if(num2.equals("0")) {
            throw new ArithmeticException("Division by zero bro fix this"); //manually throw the arithmetic exception yourself using the throw keyword along with a custom message instead of depending on the arithmetic exception in division.java.
        }
        System.out.println(division.divide(num1,num2));
    }
}
