package com.eazybytes.exception;

import java.util.logging.Logger;

public class MultipleCatchDemo {
    private static Logger logger = Logger.getLogger(MultipleCatchDemo.class.getName());
    public static void main(String[] args) {
        String input=null;
        try {
            input.toUpperCase();
        } catch(NullPointerException ex) {
            logger.severe("the value of input is null. a null pointer exception occured");
        }
    }
}
