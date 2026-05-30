package com.bms.bms_core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Table(name = "bookings" , indexes = {
        @Index(name = "idx_customer_booking", columnList = "customer_sys_id"),
        @Index(name = "idx_show_booking", columnList = "show_sys_id"),
        @Index(name = "idx_booking_status", columnList = "status")
})
@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends GlobalRecords{
    @ManyToOne
    @JoinColumn(name = "customer_sys_id")
    private Customer customer;
    @ManyToOne
    @JoinColumn(name = "show_sys_id")
    private Show show;

    @OneToOne(cascade =  CascadeType.ALL, orphanRemoval = true)
    private List<BookedSeat> bookedSeats;

    
}
