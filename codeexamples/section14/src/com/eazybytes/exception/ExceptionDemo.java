package com.eazybytes.exception;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class ExceptionDemo {
    private static Logger logger = Logger.getLogger(ExceptionDemo.class.getName());
    public static void main(String[] args) {
        try{
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter a number");
            int number = scanner.nextInt();//runtime exception if you enter alphabetical input
            System.out.println(number);
            scanner.close();
        }catch (InputMismatchException ex) {
            //System.out.println(ex.getCause());
            //System.out.println(ex.getStackTrace());
            ex.printStackTrace();
            logger.severe("please provide input in numerical format and try again");
            //System.out.println("please provide input in numerical format and try again");
        }

    }
}
