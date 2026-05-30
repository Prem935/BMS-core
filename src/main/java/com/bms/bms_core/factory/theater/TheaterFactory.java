package com.bms.bms_core.factory.theater;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.dto.TheaterCreateRequest;
import com.bms.bms_core.models.Location;
import com.bms.bms_core.models.Theater;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.utilities.CommonUtility;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TheaterFactory {

    public Theater createTheater(TheaterCreateRequest theaterCreateRequest, Location location, TheaterOwner theaterOwner){
        Theater theater = Theater.builder()
                .theaterName(theaterCreateRequest.getTheaterName())
                .owner(theaterOwner)
                .location(location)
                .build();
        CommonUtility.setGlobalRecordFields(theater,
                Constants.theaterEntityName,
                theaterOwner.getId(),
                theaterOwner.getId());
        return theater;
    }
}
