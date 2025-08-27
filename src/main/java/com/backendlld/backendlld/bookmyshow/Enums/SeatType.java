package com.backendlld.backendlld.bookmyshow.Enums;

import com.backendlld.backendlld.bookmyshow.Modals.BaseModals;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class  SeatType extends BaseModals {
   private  String type  ;
}
