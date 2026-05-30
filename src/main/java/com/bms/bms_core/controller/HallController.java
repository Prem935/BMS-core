package com.bms.bms_core.controller;

import com.bms.bms_core.dto.HallCreateRequest;
import com.bms.bms_core.models.Hall;
import com.bms.bms_core.models.Show;
import com.bms.bms_core.service.HallService;
import com.bms.bms_core.service.ShowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("api/v1/hall")
public class HallController {

    private HallService hallService;
    private ShowService showService;

    @Autowired
    public HallController(HallService hallService, ShowService showService){
        this.hallService = hallService;
        this.showService = showService;
    }

    /**
     *
     * @param theaterOwnerId
     * @param theaterId
     * @param hallCreateRequest
     * @return
     */
    @PostMapping("/register")
    public ResponseEntity<Hall> registerHall(
            @RequestParam UUID theaterOwnerId,
            @RequestParam UUID theaterId,
            @RequestBody HallCreateRequest hallCreateRequest
            ){
        log.info("[HallController]: RegisterHall method triggered with following details theaterOwnerId: {}, theaterId: {}, hallCreateRequest: {}", theaterOwnerId.toString(), theaterId.toString(), hallCreateRequest.toString());
        Hall hall = hallService.registerHall(theaterOwnerId, theaterId, hallCreateRequest);
        return new ResponseEntity<>(hall, HttpStatus.CREATED);
    }

    @GetMapping("/shows/all")
    public ResponseEntity<List<Show>> getAllShowsByHallId(@RequestParam UUID hallId){
        List<Show> shows = showService.getAllShowsByHallSysId(hallId);
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }
}
