package com.eazybytes.app;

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
