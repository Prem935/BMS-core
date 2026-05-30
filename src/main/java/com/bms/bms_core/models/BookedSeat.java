package com.bms.bms_core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "booked_seats")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class BookedSeat {
    private String seatId;
    @ManyToOne
    private Show show;
}
