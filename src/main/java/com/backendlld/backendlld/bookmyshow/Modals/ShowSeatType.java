package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.SeatType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeatType extends BaseModals {
    @ManyToOne
    private Show show ;
    @ManyToOne
    private SeatType seatType ;
    private  Double price ;

}
