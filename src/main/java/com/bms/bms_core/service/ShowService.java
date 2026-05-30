package com.bms.bms_core.service;

import com.bms.bms_core.dto.SeatStatusResponse;
import com.bms.bms_core.dto.ShowCreateRequest;
import com.bms.bms_core.enums.SeatStatus;
import com.bms.bms_core.exceptions.OverlappingtimeException;
import com.bms.bms_core.exceptions.RecordNotFoundException;
import com.bms.bms_core.factory.show.ShowFactory;
import com.bms.bms_core.models.*;
import com.bms.bms_core.repositories.ShowRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class ShowService {

    private TheaterService theaterService;
    private UserService userService;
    private HallService hallService;
    private ShowFactory showFactory;
    private ShowRepository showRepository;
    private BookedSeatService bookedSeatService;

    @Autowired
    public ShowService(
            TheaterService theaterService,
            HallService hallService,
            UserService userService,
            ShowFactory showFactory,
            ShowRepository showRepository,
            BookedSeatService bookedSeatService){
        this.theaterService = theaterService;
        this.hallService = hallService;
        this.userService = userService;
        this.showFactory = showFactory;
        this.showRepository = showRepository;
        this.bookedSeatService = bookedSeatService;
    }

    public Show createShow(UUID theaterOwnerSysId, UUID hallSysId, ShowCreateRequest showCreateRequest
            ){
        TheaterOwner theaterOwner = userService.getTheaterOwnerBySysId(theaterOwnerSysId);
        Hall hall = hallService.getHallBySysId(hallSysId);
        Show show = showFactory.createShow(showCreateRequest, theaterOwner, hall);

        if(isShowOverLapping(show)){
            throw new OverlappingtimeException("Show with same timings already present");
        }
        return this.saveShow(show);
    }

    public boolean isShowOverLapping(Show show){
        List<Show> alreadyCreatedShows = showRepository.findByHall(show.getHall());
        Collections.sort(alreadyCreatedShows, (a,b) -> Math.toIntExact(a.getShowStartTimeInSeconds() - b.getShowStartTimeInSeconds()));

        for(Show s : alreadyCreatedShows){
            if(s.getShowEndTimeInSeconds() >= show.getShowStartTimeInSeconds()){
                return  true;
            }
        }
        return false;
    }

    public Show saveShow(Show show){
        return showRepository.save(show);
    }

    public Show getShowBySysId(UUID showSysId){
        Optional<Show> show = showRepository.findById(showSysId);
        if(show.isEmpty()){
            throw new RecordNotFoundException(String.format("Show with sysId %s does not exist", showSysId.toString()));
        }
        return show.get();
    }

    public List<Show> getAllShowsByHallSysId(UUID hallSysId){
        Hall hall = hallService.getHallBySysId(hallSysId);
        return showRepository.findByHall(hall);
    }

    public List<SeatStatusResponse> getSeatStatusByShowSysId(UUID showSysId){
        Show show = this.getShowBySysId(showSysId);
        Hall hall = show.getHall();

        List<HallRowMapping> hallRowMappings = hallService.getAllRowMappingByHall(hall);
        List<SeatStatusResponse> seatStatusResponses = new ArrayList<>();

        for(HallRowMapping hallRowMapping : hallRowMappings){
            String rowRange = hallRowMapping.getRowRange();
            int seatCountPerRow = Integer.parseInt(hallRowMapping.getSeatCount());
            char stRow = rowRange.charAt(0);
            char enRow = rowRange.charAt(2);

            for(char i=stRow;i<=enRow;i++){
                for(int j=1;j<=seatCountPerRow;j++){
                    String seatId = i +"-"+j;
                    boolean isBooked = bookedSeatService.isSeatAlreadyBooked(seatId, showSysId);
                    SeatStatusResponse seatStatusResponse = SeatStatusResponse.builder()
                            .seatStatus(isBooked ? SeatStatus.BOOKED : SeatStatus.NOT_BOOKED)
                            .seatNumber(seatId)
                            .hallId(hall.getId())
                            .theaterId(hall.getTheater().getId())
                            .showId(show.getId())
                            .seatType(hallRowMapping.getSeatType())
                            .build();
                    seatStatusResponses.add(seatStatusResponse);
                }
            }
        }
        return seatStatusResponses;
    }

    public List<Show> getShowsByTheaterSysId(UUID theaterSysId){
        Theater theater = theaterService.getTheaterBySysId(theaterSysId);
        return showRepository.findByHall_Theater(theater);
    }
}
