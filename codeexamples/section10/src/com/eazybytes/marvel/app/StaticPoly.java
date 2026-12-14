package com.eazybytes.marvel.app;

import com.eazybytes.marvel.heroes.IronMan;

//Static polymorphism (compile time): method overloading
public class StaticPoly {
    public static void main(String[] args) {
        IronMan ironMan = new IronMan();
        ironMan.eat("Pasta"); //calls the subclass eat method which has overridden the eat method in person
        ironMan.eat("Pasta",1); //calls the overloaded method
    }
}
