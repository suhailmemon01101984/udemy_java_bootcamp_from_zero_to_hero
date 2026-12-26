package com.eazybytes.input;

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name:");
        //String name = sc.next();//next is only capable to read the next word so better to do next line
        String name = sc.nextLine();
        System.out.println("enter your age:");
        int age = sc.nextInt();
        System.out.println("Hello "+name+" You age is "+age+" years old");
        sc.close();
    }
}
