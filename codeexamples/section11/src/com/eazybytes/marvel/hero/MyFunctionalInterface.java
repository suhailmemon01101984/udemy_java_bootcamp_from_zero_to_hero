package com.eazybytes.marvel.hero;

@FunctionalInterface
public interface MyFunctionalInterface {
    void myMethod();

    //functional interface is an interface with exactly 1 abstract method. you can't have more. you can have default/static methods but only 1 abstract method allowed.
    //void myMethod1();
}
