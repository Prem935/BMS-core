package com.bms.bms_core.service;

import com.bms.bms_core.models.BookedSeat;
import com.bms.bms_core.repositories.BookedSeatRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class BookedSeatService {
    private BookedSeatRepository bookedSeatRepository;

    @Autowired
    public BookedSeatService(BookedSeatRepository bookedSeatRepository){
        this.bookedSeatRepository = bookedSeatRepository;
    }

    public boolean isSeatAlreadyBooked(String seatId, UUID showSysId){
        BookedSeat bookedSeat = bookedSeatRepository.getBookedSeatBySeatIdAndShowSysId(seatId, showSysId);
        if(bookedSeat == null) return false;
        return true;
    }
}
