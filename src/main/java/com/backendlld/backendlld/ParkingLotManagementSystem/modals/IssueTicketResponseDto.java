package com.backendlld.backendlld.ParkingLotManagementSystem.modals;

import java.util.Date;

public class IssueTicketResponseDto {
    String ticketNumber ;
    Date entryTime ;
    String slotNumber;

    public IssueTicketResponseDto(String ticketNumber, Date entryTime, String slotNumber) {
        this.ticketNumber = ticketNumber;
        this.entryTime = entryTime;
        this.slotNumber = slotNumber;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }
}
