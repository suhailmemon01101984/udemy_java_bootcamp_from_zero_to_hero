package com.eazybytes.log;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingDemo {
    private static Logger logger = Logger.getLogger(LoggingDemo.class.getName());

    public static void main(String[] args) {
        logger.info("this is info level logging");
        logger.log(Level.INFO, "this is info level logging");
        logger.warning("this is warning level logging");
        logger.log(Level.WARNING, "this is warning level logging");
        logger.severe( "this is severe level logging");
    }
}
