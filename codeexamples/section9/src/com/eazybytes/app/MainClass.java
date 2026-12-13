package com.eazybytes.app;
//java.lang package is the only package that you don't need to explicitly import. this package contains basic stuff like string class, integer class which you can use directly without importing java.lang package explicitly

import com.eazybytes.model.Employee;
import com.eazybytes.model.Person;
import com.eazybytes.model.Vehicle;
import com.eazybytes.service.VehicleService;
import com.eazybytes.utility.MyConstants;
import static com.eazybytes.utility.MyConstants.TAX_RATE;
import static com.eazybytes.utility.MyConstants.SHIPPING_COST;
import static com.eazybytes.utility.MyConstants.calculateTotatCost;
//import com.eazybytes.model.Employee;
//import com.eazybytes.model.Vehicle;


public class MainClass {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        Employee employee = new Employee();
        VehicleService vehicleService = new VehicleService();
        System.out.println(MyConstants.TAX_RATE);
        System.out.println(MyConstants.SHIPPING_COST);

        System.out.println(TAX_RATE);//no need to put <classname>. as long as you have the above import static statements to import the variable
        System.out.println(SHIPPING_COST);//no need to put <classname>. as long as you have the above import static statements to import the variable

        System.out.println(MyConstants.calculateTotatCost(9.99));
        System.out.println(calculateTotatCost(9.99));//no need to put <classname>. as long as you have the above import static statements to import the method

        MyOuterClass.MyInnerClass myInnerClass = new MyOuterClass.MyInnerClass(); //the moment i make myinnerclass private in myouterclass.java file this statement will not work. as long as i make myinnerclass public or protected it should work fine. protected works because mainclass and myouterclass are inside the same package. protected means code in the same package can use it, and so can subclasses, even subclasses in a different package
        myInnerClass.display(); //note that the moment i make myinnerclass private, i can't access this method even though it's public. because it doesn't matter the method is public if the class of this method is private you can't access it.

        Person person = new Person();
        //person.firstName = "john"; //this fails because inside person.java String firstName is written so that means default access modifier. since this file is in a different package vs person.java you can't access. this statement starts working the moment i change String firstName; to public String firstName;
//        person.lastName = "doe";
//        person.age = 25;
//        person.salary = 100000;

        person.setFirstName("john");
        person.setLastName("doe");
        person.setAge(25);
        person.setSalary(100000);

        System.out.println(person.getFirstName());
        System.out.println(person.getLastName());
        System.out.println(person.getAge());
        System.out.println(person.getSalary());

    }
}
