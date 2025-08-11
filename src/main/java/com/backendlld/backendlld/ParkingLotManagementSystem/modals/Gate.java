package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.GateStatus;
import com.backendlld.backendlld.ParkingLotManagementSystem.enums.GateType;

import java.util.List;

public class Gate {
    GateType type ;
//    List<GateType> gate ;
    GateStatus status ;
    Operator operator;
    Integer gateNumber ;
}
