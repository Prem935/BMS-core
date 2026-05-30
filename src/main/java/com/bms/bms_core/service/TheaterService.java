package com.bms.bms_core.service;

import com.bms.bms_core.dto.TheaterCreateRequest;
import com.bms.bms_core.exceptions.RecordNotFoundException;
import com.bms.bms_core.factory.theater.TheaterFactory;
import com.bms.bms_core.models.Location;
import com.bms.bms_core.models.Theater;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.repositories.TheaterRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class TheaterService {
    @Autowired
    private UserService userService;
    @Autowired
    private LocationService locationService;
    @Autowired
    private TheaterFactory theaterFactory;
    @Autowired
    private TheaterRepository theaterRepository;

    public Theater createTheater(TheaterCreateRequest theaterCreateRequest, UUID sysId){
        TheaterOwner theaterOwner = userService.getTheaterOwnerBySysId(sysId);
        Location location = theaterCreateRequest.getLocation();
        location = locationService.createLocation(location);

        Theater theater = theaterFactory.createTheater(theaterCreateRequest,location,theaterOwner);
        return theaterRepository.save(theater);
    }

    public Theater getTheaterBySysId(UUID sysId){
        Optional<Theater> theater = theaterRepository.findById(sysId);
        if(theater.isEmpty()){
            throw new RecordNotFoundException(String.format("Theater with sysId %s does not exist in the system", sysId.toString()));
        }
        return theater.get();
    }

    public List<Theater> getTheatersByCity(String city){
        return theaterRepository.findByLocation_CityIgnoreCase(city);
    }

    public List<Theater> getAllTheaterByUserSysId(UUID userSysId){
        TheaterOwner theaterOwner = userService.getTheaterOwnerBySysId(userSysId);
        return theaterRepository.findByOwner(theaterOwner);
    }
}
