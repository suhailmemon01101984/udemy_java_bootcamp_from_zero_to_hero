package com.eazybytes.exception;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class ExceptionDemo {
    private static Logger logger = Logger.getLogger(ExceptionDemo.class.getName());
    public static void main(String[] args) {
        Scanner scanner = null; //this is written here so that finally block can access this scanner object.
        try{
            scanner = new Scanner(System.in);
            System.out.println("Enter a number");
            int number = scanner.nextInt();//runtime exception if you enter alphabetical input
            System.out.println(number);
            scanner.close();
        }catch (InputMismatchException ex) { //this catch block only executed if input mismatch happens. if you need this catch block to be executed for any kind of exception then replace catch (InputMismatchException ex) with catch (Exception ex). then this catch block will execute in case any exception happens not just input mismatch
            //System.out.println(ex.getCause());
            //System.out.println(ex.getStackTrace());
            ex.printStackTrace();
            logger.severe("please provide input in numerical format and try again");
            //System.out.println("please provide input in numerical format and try again");
        }finally { //this block is optional. finally is always executed
            logger.info("finally block being executed");
            if(scanner != null) {
                scanner.close();
            }
        }

    }
}
