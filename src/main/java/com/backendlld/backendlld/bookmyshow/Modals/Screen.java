package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.Features;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Screen extends BaseModals {
    private String name ;
    // do we meed seets
    @OneToMany
    private List<Seat> seats;

    @Enumerated(EnumType.ORDINAL)
    @ElementCollection  // padhna hai isko
    private  List<Features> features;
    @ManyToOne
    private Theater theater ;

}
