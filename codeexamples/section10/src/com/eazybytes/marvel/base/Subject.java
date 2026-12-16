package com.eazybytes.marvel.base;

//you can't have abstract methods inside normal class. the class need to be an abstract class as well
//also once you create a class as abstract, you can't create objects of that class. jave doesn't allow creation of objects for classes that have
//abstract methods inside them.
//you can create an abstract class without having any abstract methods but the reverse is not true. the moment you have one abstract method, you must create the class as abstract class
//an abstract class can contain both kind of methods abstract methods or regular methods. regular methods aka concrete methods
public abstract class Subject {

    //you cannot have private constructors defined inside abstract class. this is because whenever subclass is instantiated the first thing that runs
    //is the super class constructor and if the superclass constructor is private then how will it work.


    public int marks;
    public static final int MIN_MARKS = 0;

    //implement normal or concrete methods (concrete methods is any method that is not of type abstract) which will be common for any subclass in the superclass like this regular concrete method here. regardless of the subject totalmarks will always be 100
    public int totalMarks() {
        return 100;
    }

    //abstracted method. basically a blank method in superclass that other subclass will change based on their own specific logic
    //teaching method will be different for different subclasses hence this method is implemented as an abstract method
    //you can't create abstract method as private. because if you do it as private it can't be inherited by the subclass
    //also can't create abstract methods as static. because static methods belong at class level. they can't belong to objects or subclass.
    //in the case of abstract methods it needs to be such so that subclass can inherit it
    public abstract void teach();
}
