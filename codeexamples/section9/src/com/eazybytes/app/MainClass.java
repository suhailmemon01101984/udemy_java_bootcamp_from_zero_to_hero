package com.eazybytes.app;
//java.lang package is the only package that you don't need to explicitly import. this package contains basic stuff like string class, integer class which you can use directly without importing java.lang package explicitly

import com.eazybytes.model.Employee;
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

    }
}
