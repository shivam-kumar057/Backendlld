package com.backendlld.backendlld.bookmyshow.Modals;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Region extends BaseModals {
    private  String name;
    @OneToMany
    List<Theater> theaters;
}
