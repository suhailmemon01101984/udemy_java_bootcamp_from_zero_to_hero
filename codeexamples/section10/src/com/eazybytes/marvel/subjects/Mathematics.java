package com.eazybytes.marvel.subjects;

import com.eazybytes.marvel.base.Subject;

//if you create a subclass of an abstract class then it too should either be an abstract class itself or it should have a method that overrides
//the method which is defined as abstract in the superclass
public class Mathematics extends Subject {
    @Override
    public void teach() {
        System.out.println("i am trying to teach mathematics");
    }
}
