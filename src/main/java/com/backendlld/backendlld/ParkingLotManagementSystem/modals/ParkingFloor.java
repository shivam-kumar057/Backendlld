package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.FloorStatus;

import java.util.List;

public class ParkingFloor  extends  BaseClass{
    Integer floorNumber ;
    FloorStatus status ;
    List<ParkingSlot> parkingSlots ;
    List<AllowedVehicle> allowedVehicles ;

}
