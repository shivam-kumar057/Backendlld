package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.SeatStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Seat  extends  BaseModals {
    Integer row;
    private Integer column;
    private String seatNo;

    @ManyToOne
    private Screen screen;
    @Enumerated(EnumType.ORDINAL)
    private SeatStatus seatStatus ;

}
