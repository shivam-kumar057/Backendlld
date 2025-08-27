package com.backendlld.backendlld.bookmyshow.Modals;

import com.backendlld.backendlld.bookmyshow.Enums.PaymentGateway;
import com.backendlld.backendlld.bookmyshow.Enums.PaymentMode;
import com.backendlld.backendlld.bookmyshow.Enums.PaymentStatus;
import com.backendlld.backendlld.bookmyshow.Modals.BaseModals;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Payment extends BaseModals {

    @ManyToOne
    @JoinColumn(name = "booking_id") // foreign key column in payment table
    private Booking booking;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    @Enumerated(EnumType.STRING)
    private PaymentGateway paymentGateway;

    private Double amount;
    private String transactionId;
}
