package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.PaymentStatus;
import com.backendlld.backendlld.bookmyshow.Enums.SeatStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeat extends  BaseModals  {
    @ManyToOne
    private Show show;
    @ManyToOne
    private  Seat seat ;
    @Enumerated(EnumType.ORDINAL)
    private SeatStatus seatStatus ;

}
