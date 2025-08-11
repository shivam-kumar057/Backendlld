package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.VehicleType;

public class Vehicles extends  BaseClass{
    String regNumber ;
    String ownerName ;
    String OwnerContact ;
    VehicleType vehicleType ;

    public Vehicles(String regNumber, String ownerName, String ownerContact, VehicleType vehicleType) {
        this.regNumber = regNumber;
        this.ownerName = ownerName;
        OwnerContact = ownerContact;
        this.vehicleType = vehicleType;
    }
}
