package com.eazybytes.marvel.sealed;


//a sub class of a sealed class must either be defined as final, sealed or non-sealed
//final means no further inheritance allowed of the class that is defined as final
//sealed means inheritance allowed but only to specific subclasses and again over here we will have to add permits keyword and define the classes that will be subclasses of this class
//non sealed means any class can inherit from it as long as they use the extends keyword
public non-sealed class Employee extends Person{
}
