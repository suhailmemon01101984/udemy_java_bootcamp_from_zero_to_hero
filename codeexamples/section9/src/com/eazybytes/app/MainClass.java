package com.eazybytes.app;
//java.lang package is the only package that you don't need to explicitly import. this package contains basic stuff like string class, integer class which you can use directly without importing java.lang package explicitly
import com.eazybytes.model.*; //instead of importing each sub folder you can import everything using .*
//import com.eazybytes.model.Employee;
//import com.eazybytes.model.Vehicle;
import com.eazybytes.service.VehicleService;

public class MainClass {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        Employee employee = new Employee();
        VehicleService vehicleService = new VehicleService();
    }
}
