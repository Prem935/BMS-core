package com.bms.bms_core.dto;

import com.bms.bms_core.enums.SeatStatus;
import com.bms.bms_core.enums.SeatType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatStatusResponse {

    private String seatNumber;
    @Enumerated
    private SeatStatus seatStatus;
    private String showId;
    private String theaterId;
    private String hallId;
    private SeatType seatType;
}
