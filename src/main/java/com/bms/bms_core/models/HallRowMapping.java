package com.bms.bms_core.models;

import com.bms.bms_core.enums.Currency;
import com.bms.bms_core.enums.SeatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "hall-row-mapping")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class HallRowMapping extends GlobalRecords{
    @ManyToOne
    private Hall hall;
    @Enumerated
    private SeatType seatType;
    private String rowRange;
    private String seatCount;
    private Double basePrice;
    @Enumerated
    private Currency basePriceCurrency;
}
