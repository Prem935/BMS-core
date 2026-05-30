package com.bms.bms_core.dto;

import com.bms.bms_core.enums.SeatType;
import com.bms.bms_core.models.HallRowMapping;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HallCreateRequest {
    private String hallName;
    private int seatCount;
    private List<HallRowMapping> rowMappingList;
}
