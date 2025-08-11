package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import com.backendlld.backendlld.ParkingLotManagementSystem.enums.BillStatus;

import java.util.Date;
import java.util.List;

public class Bill extends BaseClass {
     Double amount ;
     List<Payment> payments ;
     Ticket ticket ;
     Operator operator;
     Gate gate ;
     BillStatus status ;
     Date exitTime ;
}
