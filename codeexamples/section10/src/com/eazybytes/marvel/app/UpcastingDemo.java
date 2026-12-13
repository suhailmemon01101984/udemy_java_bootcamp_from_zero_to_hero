package com.eazybytes.marvel.app;

import com.eazybytes.marvel.animals.Cat;
import com.eazybytes.marvel.animals.Dog;
import com.eazybytes.marvel.base.Animal;

//what is upcasting. upcasting is what happens when you assign object of a subclass to the superclass.
public class UpcastingDemo {
    public static void main(String[] args) {
        Animal anm = new Animal();
        anm.setName("scooby");
        System.out.println(anm.getName());
        anm.eat();
        //the same method printname works for 2 objects. one is object of animal other is object of dog
        AnimalUtility.printName(anm);

        //assign object of a superclass anm which is of type animal to object of child or sub class which is type dog
        // if on the rhs there is a subclass object, and it is being assigned to a super class reference like what's happening below then this is upcasting
        anm = new Dog();
        anm.setName("charlie");
        System.out.println(anm.getName());
        anm.eat(); //uses the overriden method eat inside dog.java
        //the same method printname works for 2 objects. one is object of animal other is object of dog
        AnimalUtility.printName(anm);

        Cat cat = new Cat();
        cat.setName("snoopy");
        //since cat is a subclass of animal it too is able to do upcasting and call the printname method inside animalutility
        AnimalUtility.printName(cat);
        cat.eat(); //uses the overriden method eat inside cat.java
    }
}
