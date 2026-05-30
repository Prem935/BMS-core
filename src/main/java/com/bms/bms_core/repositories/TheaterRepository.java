package com.bms.bms_core.repositories;

import com.bms.bms_core.models.Theater;
import com.bms.bms_core.models.TheaterOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, UUID> {
    @Query("SELECT t FROM Theater t WHERE LOWER(t.location.city) = LOWER(:city)")
    List<Theater> findByLocation_CityIgnoreCase(String city);

    public List<Theater> findByOwner(TheaterOwner theaterOwner);
}
