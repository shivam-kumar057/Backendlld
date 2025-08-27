package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.Launguage;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class Movie extends  BaseModals {
    private String name ;
    private  Integer duration ;
    private List<String> actors ;
    private Double rating ;
    @Enumerated(EnumType.ORDINAL)
    @ElementCollection
    private List<Launguage> launguages ;
}
