package com.bms.bms_core.service;


import com.bms.bms_core.dto.HallCreateRequest;
import com.bms.bms_core.exceptions.RecordNotFoundException;
import com.bms.bms_core.factory.hall.HallFactory;
import com.bms.bms_core.factory.hall.HallRowMappingFactory;
import com.bms.bms_core.models.Hall;
import com.bms.bms_core.models.HallRowMapping;
import com.bms.bms_core.models.Theater;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.repositories.HallRepository;
import com.bms.bms_core.repositories.HallRowMappingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class HallService {

    private UserService userService;
    private TheaterService theaterService;
    private HallFactory hallFactory;
    private HallRepository hallRepository;
    private HallRowMappingFactory hallRowMappingFactory;
    private HallRowMappingRepository hallRowMappingRepository;

    @Autowired
    public HallService(
            UserService userService,
            TheaterService theaterService,
            HallFactory hallFactory,
            HallRepository hallRepository,
            HallRowMappingFactory hallRowMappingFactory,
            HallRowMappingRepository hallRowMappingRepository){
        this.userService = userService;
        this.theaterService = theaterService;
        this.hallFactory = hallFactory;
        this.hallRepository = hallRepository;
        this.hallRowMappingFactory = hallRowMappingFactory;
        this.hallRowMappingRepository = hallRowMappingRepository;
    }

    public Hall registerHall(UUID theaterOwnerId, UUID theaterId, HallCreateRequest hallCreateRequest){
        TheaterOwner theaterOwner = userService.getTheaterOwnerBySysId(theaterOwnerId);
        Theater theater = theaterService.getTheaterBySysId(theaterId);
        Hall hall = hallFactory.createHall(theater,hallCreateRequest,theaterOwner);
        hall = this.saveHall(hall);

        for(HallRowMapping rowMapping : hallCreateRequest.getRowMappingList()){
            rowMapping = hallRowMappingFactory.createHallRowMapping(hall,rowMapping);
            this.saveHallRowMapping(rowMapping);
        }
        return hall;
    }

    public HallRowMapping saveHallRowMapping(HallRowMapping hallRowMapping){
        return this.hallRowMappingRepository.save(hallRowMapping);
    }

    public void saveAllRowMappings(List<HallRowMapping> rowMappings){
        this.hallRowMappingRepository.saveAll(rowMappings);
    }

    public Hall saveHall(Hall hall){
        return this.hallRepository.save(hall);
    }

    public Hall getHallBySysId(UUID sysId){
        Optional<Hall> hall = hallRepository.findById(sysId);
        if(hall.isEmpty()){
            throw new RecordNotFoundException(String.format("Hall with sysId %s dosen't exist", sysId.toString()));
        }
        return hall.get();
    }

    public List<HallRowMapping> getAllRowMappingByHall(Hall hall){
        return hallRowMappingRepository.findByHall(hall);
    }
}
