package com.eazybytes.exception;
//if you run this code you will get this error as you see the exception is propagated from method 3 to method 2 to method 1
//and finally to main method
//Exception in thread "main" java.lang.NullPointerException: this is a null pointer exception propagated
//at com.eazybytes.exception.ExceptionPropagationDemo.method3(ExceptionPropagationDemo.java:15)
//at com.eazybytes.exception.ExceptionPropagationDemo.method2(ExceptionPropagationDemo.java:12)
//at com.eazybytes.exception.ExceptionPropagationDemo.method1(ExceptionPropagationDemo.java:9)
//at com.eazybytes.exception.ExceptionPropagationDemo.main(ExceptionPropagationDemo.java:5)

//but if you let's say put in a try catch block to detect null pointer exception inside body method 1 then it
//won't propagate all the way to main. it will go till method 1 and stop there
public class ExceptionPropagationDemo {
    public static void main(String[] args) {
        method1();
    }

    static void method1() {
        method2();
    }
    static void method2() {
        method3();
    }
    static void method3() {
        throw new NullPointerException("this is a null pointer exception propagated");
    }
}
