package com.backendlld.backendlld.bookmyshow.Modals;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.awt.print.Book;
import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModals {
    private String name ;
    private String number;
    @OneToMany
    private List<Booking> bookings;
}
