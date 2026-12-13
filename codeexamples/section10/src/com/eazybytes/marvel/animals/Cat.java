package com.eazybytes.marvel.animals;

import com.eazybytes.marvel.base.Animal;

public class Cat extends Animal {
    public void eat() {
        System.out.println("cat is eating"); // here i am overriding the eat method from animal with this specific method to say cat is eating instead of animal is eating
    }

    public void meow() {
        System.out.println("cat is meowing");
    }
}
