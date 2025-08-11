package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.FreeCalculationType;
import com.backendlld.backendlld.ParkingLotManagementSystem.enums.ParkingLotStatus;
import com.backendlld.backendlld.ParkingLotManagementSystem.enums.SlotAllocationType;

import java.util.List;

public class ParkingLots extends BaseClass {
    String name ;
    List<ParkingFloor>  floors ;
    List<AllowedVehicle> allowedVehicles ;
    ParkingLotStatus status ;
    List<Gate>  entryGates ;
    List<Gate>  exitGates ;
    FreeCalculationType freeCalculationType ;
    SlotAllocationType slotAllocationType; ;
}
