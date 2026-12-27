package com.eazybytes.exception;

//as soon as some other different dev sees the method divide, they will know that this method
//can give number format exception or arithmetic divide by zero exception
//whenever you are developing methods that other devs could use it's always good to warn the other devs by specifying
//details of exceptions the code could throw so that the other devs can investigate that further and add custom logic if they need to so that they handle those exceptions better
public class Division {
    public double divide(String num1, String num2) throws NumberFormatException, ArithmeticException {
        int n1 = Integer.parseInt(num1);
        int n2 = Integer.parseInt(num2);
        return n1/n2;
    }
}
