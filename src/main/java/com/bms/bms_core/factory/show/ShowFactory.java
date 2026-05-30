package com.bms.bms_core.factory.show;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.dto.ShowCreateRequest;
import com.bms.bms_core.models.Hall;
import com.bms.bms_core.models.Show;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.utilities.CommonUtility;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class ShowFactory {

    public Show createShow(ShowCreateRequest showCreateRequest, TheaterOwner theaterOwner, Hall hall){

        Long showStartTimeInSeconds = Duration.between(Constants.worldStartTime , showCreateRequest.getShowStartTime()).getSeconds();
        Long showEndTimeInSeconds = Duration.between(Constants.worldStartTime , showCreateRequest.getShowEndTime()).getSeconds();

        Show show = Show.builder()
                .showName(showCreateRequest.getShowName())
                .showStartTime(showCreateRequest.getShowEndTime())
                .hall(hall)
                .artist(showCreateRequest.getArtist())
                .shortDescription(showCreateRequest.getShortDescription())
                .showEndTime(showCreateRequest.getShowEndTime())
                .showStartTimeInSeconds(showStartTimeInSeconds)
                .showEndTimeInSeconds(showEndTimeInSeconds)
                .build();
        CommonUtility.setGlobalRecordFields(show, Constants.showEntityName, theaterOwner.getId(), theaterOwner.getId());
        return show;
    }
}
