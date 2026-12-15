package com.eazybytes.marvel.base;

public class Subject {
    public int totalMarks() {
        return 100;
    }

    //abstracted method. basically a blank method in superclass that other subclass will change based on their own specific logic
    public abstract void teach();
}
