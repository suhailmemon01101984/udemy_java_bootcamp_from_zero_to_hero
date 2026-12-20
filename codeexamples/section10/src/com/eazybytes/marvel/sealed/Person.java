package com.eazybytes.marvel.sealed;

//using sealed classes you can decide which subclass can inherit from super class and which ones don't using the permit keyword
public sealed class Person permits Student, Employee {
}
