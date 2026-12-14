package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Person;
import com.eazybytes.marvel.heroes.IronMan;

public class DynamicPoly {
    public static void main(String[] args) {
        Person person = new IronMan(); //upcasting
        person.walk(); //ironman's walk method is invoked. this is dynamic polymorphism. depending on what the person object is holding the behavior of walk method changes.if person was holding person's object instead of iron man's object the walk method invoked will be the person's walk method
        person.eat("pasta"); //ironman's eat method is invoked
        person = new Person();
        person.walk(); //person's walk method is invoked.
        person.eat("pasta"); //person's eat method is invoked
    }
}
