package com.eazybytes.exception;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
//whenever you are coding some logic that java thinks could result into a checked exception, java will force
//you to either handle that exception with a catch block or using throws keyword
public class CheckedExceptionDemo {
    public static void main(String[] args) /*for checked exception either add this statement:-> throws IOException or add the catch block below*/ {
        //try with resources statement. no need to worry about connection closing
        try(InputStreamReader isr = new InputStreamReader(System.in); BufferedReader bf = new BufferedReader(isr)) {
            System.out.println("please enter a value");
            String input = bf.readLine();
            System.out.println(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
