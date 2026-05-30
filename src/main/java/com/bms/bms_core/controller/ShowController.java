package com.bms.bms_core.controller;

import com.bms.bms_core.dto.SeatStatusResponse;
import com.bms.bms_core.dto.ShowCreateRequest;
import com.bms.bms_core.models.Show;
import com.bms.bms_core.service.ShowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/show")
@Slf4j
public class ShowController {

    private ShowService showService;

    @Autowired
    public ShowController(ShowService showService){
        this.showService = showService;
    }

    @PostMapping("/create")
    public ResponseEntity<Show> createShow(
            @RequestParam UUID theaterOwnerId,
            @RequestParam UUID hallId,
            @RequestBody ShowCreateRequest showCreateRequest
            ){
        Show show = showService.createShow(theaterOwnerId, hallId, showCreateRequest);
        return new ResponseEntity<>(show, HttpStatus.CREATED);
    }

    @GetMapping("/seat-status/{showSysId}")
    public ResponseEntity<List<SeatStatusResponse>> getSeatStatusByShowSysId(@PathVariable UUID showSysId){
        List<SeatStatusResponse> seatStatusResponses = showService.getSeatStatusByShowSysId(showSysId);
        return new ResponseEntity<>(seatStatusResponses, HttpStatus.OK);
    }

    @GetMapping("/get/{theaterSysId}")
    public ResponseEntity<List<Show>> getShowsByTheaterSysId(@PathVariable UUID theaterSysId){
        List<Show> shows = showService.getShowsByTheaterSysId(theaterSysId);
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }
}
