package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Booking extends BaseModals {
    // Booking M : 1
    @ManyToOne
    private User user ;

    private String bookingNumber ;

    // one booking will have multiple show seat will part of 1 booking
    @OneToMany
    private List<ShowSeat> showSeats ;

    private Double amount ;
    @OneToMany
    private List<Payment> payments ;

    @Enumerated(EnumType.STRING)
    private BookingStatus status ;

}

