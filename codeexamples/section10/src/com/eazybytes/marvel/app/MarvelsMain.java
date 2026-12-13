package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Person;
import com.eazybytes.marvel.heroes.IronMan;

public class MarvelsMain {
    public static void main(String[] args) {
        IronMan ironMan = new IronMan();
        //ironMan.name - this doesn't work because the class marvelsmain is not a subclass of person and it's in a different package hence if even if you create an object of a subclass ironman it still can't access the variable name coz name inside person.java is a protected variable
        ironMan.walk();//inherited method from person.java
        ironMan.eat("pasta"); //inherited method from person.java
        ironMan.sleep();//inherited method from person.java
        ironMan.usePower(); //ironman.java's own method

        Person person = new Person();
        System.out.println(person.hashCode()); //calling a method from object.java class which all java classes inherit from. object class is the default superclass for every class you create
        System.out.println(person.toString()); //calling a method from object.java class which all java classes inherit from. object class is the default superclass for every class you create

    }
}
