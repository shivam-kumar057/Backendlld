package com.backendlld.backendlld.ParkingLotManagementSystem.controllers;

import com.backendlld.backendlld.ParkingLotManagementSystem.modals.*;
import com.backendlld.backendlld.ParkingLotManagementSystem.services.TicketService;

public class TicketController {
    private TicketService ticketService ;
    public  TicketController(TicketService ticketService) {
         this.ticketService = ticketService ;
    }
    IssueTicketResponseDto createTicket(IssueTicketRequestDto issueTicketRequestDto) {
        Vehicles vehicles = new Vehicles(issueTicketRequestDto.getRegNumber() , issueTicketRequestDto.getOwnerName() , issueTicketRequestDto.getOwnerNumber() ,issueTicketRequestDto.getVehicleType());
        Gate gate = new Gate();
        Ticket ticket = ticketService.createTicket(vehicles , gate) ;
        IssueTicketResponseDto responseDto = new IssueTicketResponseDto(
                ticket.getNumber(),ticket.getEntryDate() ,
                ticket.getParkingSlot().getNumber()
        );
        return  responseDto ;
    };
}
