package com.eazybytes.marvel.hero;

//superhero is a sub interface of super interface Person
public interface SuperHero extends Person{
    //only final static public variables allowed to be created inside an interface. the keywords public static final in below statement is redundant/optional
    //Every variable in an interface is automatically public static final, even if you don't write those keywords
    public static final String UNIVERSE_NAME = "Marvel";

    //An abstract method is a method that is declared without a body. It says what must be done but not how. Each subclass has to provide the actual code.
    //Abstract method inside an interface: automatically public abstract. you don't need to explicitly mention this
    public String usePower();

    //An abstract method is a method that is declared without a body. It says what must be done but not how. Each subclass has to provide the actual code.
    //Abstract method inside an interface: automatically public abstract. you don't need to explicitly mention this
    public String stopVillain(char c);

    //the moment i add the below line: String trackLiveLocation(); it creates errors in all the other implementation classess like
    //ironman, spiderman, captain america with the error that this is a new abstract method and by rules, it needs to be implemented in those
    //specific classes with their own logic. this is the reason why default methods were implemented. default methods is a way to change and add methods
    //to interfaces in future without causing downstream errors in other classess who are coded as implementation classess of the said interface
    String trackLiveLocation();
}
