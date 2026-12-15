package com.eazybytes.marvel.base;

//you can't have abstract methods inside normal class. the class need to be an abstract class as well
public abstract class Subject {
    public int totalMarks() {
        return 100;
    }

    //abstracted method. basically a blank method in superclass that other subclass will change based on their own specific logic
    public abstract void teach();
}
