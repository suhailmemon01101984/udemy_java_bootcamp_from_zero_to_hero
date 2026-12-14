package com.eazybytes.marvel.heroes;

import com.eazybytes.marvel.base.Person;

//when you press command F12, calculate age shows up when you make calculateage in person.java as public or protected. but when you define calculateage method in person.java as public or default then it does not show up
//when you press command F12, noOfHands is available for use because it is defined as public or protected in person.java. if this variable was default or private it won't be available
public class IronMan extends Person {
    public void usePower() {
        System.out.println("iron man is using power");
    }

    @Override //annoation indicating that we are overriding walk method in person.jave with ironman specific method walk inside ironman.java
    //overridden method should not be more restricted than the same method in superclass. for eg in person, walk is public so you can't have walk inside ironman as something less than public like private protected or default
    public void walk() {
        System.out.println("ironwalk walking in his suit");
    }

    @Override
    public void eat(String food) {
        super.eat("pasta"); //call the method in the superclass
        System.out.println("iron man is eating the food " + food);
    }

    //overloaded methods if you press command F12 you will see 3 eat methods
    private void eat() {
        System.out.println("method overloading 1");
    }
    //overloaded methods if you press command F12 you will see 3 eat methods
    protected void eat(String food, int quantity) {
        System.out.println("method overloading 2");
    }

    public void callOverriddenEatMethod() {
        super.eat("pasta"); //if i were to change this and remove super. then whenever this method is invoked it will call the eat method inside ironman.java instead of person.java
    }
}
