package com.eazybytes.exception;

import java.util.logging.Logger;

public class MultipleCatchDemo {
    private static Logger logger = Logger.getLogger(MultipleCatchDemo.class.getName());
    public static void main(String[] args) {
        String input=null; //this triggers the first catch block if you comment out the input="suhail" statement below
        try {
            input="suhail";
            input.toUpperCase();
            logger.info(input);
            input = input.substring(1,10);//this will trigger the second catch block
            logger.info(input);
        } catch(NullPointerException ex) {
            logger.severe("the value of input is null. a null pointer exception occured");
        } catch (StringIndexOutOfBoundsException | ArrayIndexOutOfBoundsException ex) { //triggers this catch block if string index out of bounds happens or array out of bounds happens
            logger.severe("StringIndexOutOfBoundsException occured. please check your data");
        } catch(Exception ex) {
            //basically define any number of catch blocks for specific exceptions finally do a generic exception catch block as well
            logger.severe("Exception occured. please check your data"); //make sure generic exception is the last exception catch block not the first.
        }
    }
}
