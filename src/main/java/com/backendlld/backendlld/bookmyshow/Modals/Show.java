package com.backendlld.backendlld.bookmyshow.Modals;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Show extends BaseModals {
    private Date startTime;
    private Date endTime ;
    @ManyToOne
    private Movie movie ;
    @ManyToOne
    private Screen screen ;
    // show is a function

    @OneToMany
    private List<ShowSeat> showSeats;
//    @ManyToOne
//    private List<ShowSeatType> showSeatType ;
}
