package com.eazybytes.marvel.app;


import com.eazybytes.marvel.animals.Cat;
import com.eazybytes.marvel.animals.Dog;
import com.eazybytes.marvel.base.Animal;

//what is downcasting.opposite of upcasting. upcasting is what happens when you assign object of a subclass to the superclass.
//downcasting is what happens when you assign object of a superclass to the subclass
public class DowncastingDemo {
    public static void main(String[] args) {
        Animal anm;
        Dog dog = new Dog();
        anm = dog; //upcasting
        //dog = anm; //downcasting this gives compilation error
        dog = (Dog) anm; //this work (downcasting)
        //Cat cat = (Cat) anm; // this fails upon run time, class cast exception, because anm is already holding dog object when we executed anm = dog above and since we are trying to assign this dog object to cat, it won't work.

        //to avoid above runtime failure do if block. if anm holds cat object then only do downcast else don't
        if(anm instanceof Cat) {
            Cat cat = (Cat) anm;
        }

        AnimalUtility.performAction(anm);
        AnimalUtility.performAction(dog);
        Cat cat = new Cat();
        AnimalUtility.performAction(cat);

    }
}
