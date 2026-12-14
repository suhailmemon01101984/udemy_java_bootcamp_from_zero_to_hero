package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Person;
import com.eazybytes.marvel.heroes.IronMan;

public class DynamicPoly {
    public static void main(String[] args) {
        Person person = new IronMan(); //upcasting
        person.walk(); //ironman's walk method is invoked. this is dynamic polymorphism. depending on what the person object is holding the behavior of walk method changes.if person was holding person's object instead of iron man's object the walk method invoked will be the person's walk method
        person.eat("pasta"); //ironman's eat method is invoked
        //person.callOverriddenEatMethod; // doesn't work coz this method is inside ironman and not inside person. person cannot call a method of a subclass which is specific to that subclass
        person = new Person();
        person.walk(); //person's walk method is invoked.
        person.eat("pasta"); //person's eat method is invoked
        //person.callOverriddenEatMethod; // doesn't work coz this method is inside ironman and not inside person. person cannot call a method of a subclass which is specific to that subclass
        IronMan ironMan = new IronMan();
        ironMan.callOverriddenEatMethod(); //this calls the super.eat method which means it calls the eat method inside person.java and hence it prints person is eating the food pasta
    }
}
