package com.bms.bms_core.controller;

import com.bms.bms_core.dto.TheaterCreateRequest;
import com.bms.bms_core.exceptions.UserNotFoundException;
import com.bms.bms_core.models.Theater;
import com.bms.bms_core.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/theatre")
public class TheatreController {

    @Autowired
    private TheaterService theaterService;

    /**
     * userId - the user who wants to create a theater
     * @param theaterCreateRequest
     * @param userId
     * @return
     */
    @PostMapping("/create")
    public ResponseEntity createTheater(
            @RequestBody TheaterCreateRequest theaterCreateRequest,
            @RequestParam UUID userId
            ){
        Theater theater = theaterService.createTheater(theaterCreateRequest, userId);
        return  new ResponseEntity<>(theater, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<List<Theater>> getTheaterByCity(@RequestParam String city){
        List<Theater> theaters = theaterService.getTheatersByCity(city);
        return new ResponseEntity<>(theaters, HttpStatus.OK);
    }
    
    @GetMapping("/get/all/{userSysId}")
    public ResponseEntity<List<Theater>> getAllTheaterByUserSysId(@PathVariable UUID userSysId){
        List<Theater> theaters = theaterService.getAllTheaterByUserSysId(userSysId);
        return new ResponseEntity<>(theaters, HttpStatus.OK);
    }
}
