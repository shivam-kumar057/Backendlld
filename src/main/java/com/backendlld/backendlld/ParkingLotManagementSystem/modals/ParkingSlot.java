package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.ParkingLotStatus;
import com.backendlld.backendlld.ParkingLotManagementSystem.enums.ParkingSlotStatus;

import java.util.List;

public class ParkingSlot extends  BaseClass {
    List<AllowedVehicle> allowedVehicles ;
    String number ;
    ParkingSlotStatus parkingSlotStatus;
    ParkingFloor floor ;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public ParkingSlotStatus getParkingSlotStatus() {
        return parkingSlotStatus;
    }

    public void setParkingSlotStatus(ParkingSlotStatus parkingSlotStatus) {
        this.parkingSlotStatus = parkingSlotStatus;
    }

    public ParkingFloor getFloor() {
        return floor;
    }

    public void setFloor(ParkingFloor floor) {
        this.floor = floor;
    }

    public List<AllowedVehicle> getAllowedVehicles() {
        return allowedVehicles;
    }

    public void setAllowedVehicles(List<AllowedVehicle> allowedVehicles) {
        this.allowedVehicles = allowedVehicles;
    }
}
