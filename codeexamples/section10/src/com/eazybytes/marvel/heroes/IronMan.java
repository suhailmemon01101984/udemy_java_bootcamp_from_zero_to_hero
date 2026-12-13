package com.eazybytes.marvel.heroes;

import com.eazybytes.marvel.base.Person;

//when you press command F12, calculate age shows up when you make calculateage in person.java as public or protected. but when you define calculateage method in person.java as public or default then it does not show up
public class IronMan extends Person {
    public void usePower() {
        System.out.println("iron man is using power");
    }
}
