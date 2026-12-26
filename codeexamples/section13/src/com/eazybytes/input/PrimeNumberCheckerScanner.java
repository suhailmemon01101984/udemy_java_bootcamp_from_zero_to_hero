package com.eazybytes.input;

import java.util.Scanner;

public class PrimeNumberCheckerScanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter a numeric value");
        int num = sc.nextInt();
        boolean isPrime = isPrime(num);
        if(isPrime){
            System.out.println("number is prime");
        }else {
            System.out.println("number is not prime");
        }
        sc.close();
    }

    private static boolean isPrime(int num) {
        if(num<=1) {
            return false;
        }
        for(int i=2; i<Math.sqrt(num); i++) {
            if(num%i==0) {
                return false;
            }
        }
        return true;
    }
}
