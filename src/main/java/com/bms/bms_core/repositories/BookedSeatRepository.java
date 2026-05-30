package com.bms.bms_core.repositories;

import com.bms.bms_core.models.BookedSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface BookedSeatRepository extends JpaRepository<BookedSeat, UUID> {
    @Query(value = """ 
                    SELECT bs.sys_id, bs.seat_id, bs.show_sys_id,
                    gr.id, gr.created_at, gr.updated_at, gr.created_by, gr.updated_by
                    FROM booked_seats bs
                    INNER JOIN global_records gr ON bs.sys_id = gr.sys_id
                    WHERE bs.seat_id = :seatId AND bs.show_sys_id = :showSysId
                    """, nativeQuery = true)
    public BookedSeat getBookedSeatBySeatIdAndShowSysId(String seatId, UUID showSysId);
}
