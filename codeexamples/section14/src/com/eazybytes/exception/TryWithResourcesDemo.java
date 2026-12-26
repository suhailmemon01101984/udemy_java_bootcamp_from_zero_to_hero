package com.eazybytes.exception;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class TryWithResourcesDemo {
    private static Logger logger = Logger.getLogger(TryWithResourcesDemo.class.getName());
    public static void main(String[] args) {
        //the below try block is a try with resources block it has the resource scanner declaration in the parantheses. whenever you do try with resources, the catch block and finally block are both optional.
        //if you just have a regular try block though then catch block is mandatory and finally is optional
        try(Scanner scanner = new Scanner(System.in)){ //no need for final block if you do try with resources mentioned inside parantheses. scanner connection will close in all scenarios if you do try like this. you can still do a finally section as well for other scenarios but as far as making sure that connections of resources are closed you don't need to do that.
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
        }

    }
}
