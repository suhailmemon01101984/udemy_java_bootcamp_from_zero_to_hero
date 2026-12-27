package com.eazybytes.exception;

import java.io.*;

//whenever you are coding some logic that java thinks could result into a checked exception, java will force
//you to either handle that exception with a catch block or using throws keyword
//examples: ioexception, filenotfoundexception, sqlexception
//any other exceptions or errors that do not fit into the above category are unchecked exceptions. for eg:
//nullpointer exception, array out of bounds exception, arithmetic exception divide by zero, out of memory errors, stack overflow errors
//are all examples of unchecked errors / unchecked exceptions coz compiler won't force you to do exception handling for these
//it will simply throw an error ergo: runtime exception or error as it runs into it.
public class CheckedExceptionDemo {
    public static void main(String[] args) /*for checked exception either add this statement:-> throws IOException or add the catch block below*/ {
        //try with resources statement. no need to worry about connection closing
        try(InputStreamReader isr = new InputStreamReader(System.in); BufferedReader bf = new BufferedReader(isr)) {
            System.out.println("please enter a value");
            String input = bf.readLine();
            System.out.println(input);
            CheckedExceptionDemo.readFile();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void readFile() {
        try{
            FileReader fileReader = new FileReader("/Users/suhailmemon/Downloads/quotes1.txt"); //this file does not exist. run the whole code and you will see stack trace of file not found exception
        } catch(FileNotFoundException ex) {
            ex.printStackTrace();
        }
    }
}
