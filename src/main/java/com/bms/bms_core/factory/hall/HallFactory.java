package com.bms.bms_core.factory.hall;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.dto.HallCreateRequest;
import com.bms.bms_core.models.Hall;
import com.bms.bms_core.models.Theater;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.utilities.CommonUtility;
import org.springframework.stereotype.Component;

@Component
public class HallFactory {

    public Hall createHall(Theater theater, HallCreateRequest hallCreateRequest, TheaterOwner theaterOwner){
        Hall hall = Hall.builder()
                .hallName(hallCreateRequest.getHallName())
                .seatCount(hallCreateRequest.getSeatCount())
                .theater(theater)
                .build();
        CommonUtility.setGlobalRecordFields(hall, Constants.hallEntityName, theaterOwner.getId(), theaterOwner.getId());
        return hall;
    }
}
