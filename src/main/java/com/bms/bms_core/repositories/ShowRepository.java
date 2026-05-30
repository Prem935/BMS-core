package com.bms.bms_core.repositories;

import com.bms.bms_core.models.Hall;
import com.bms.bms_core.models.Show;
import com.bms.bms_core.models.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ShowRepository extends JpaRepository<Show, UUID> {
    public List<Show> findByHall(Hall hall);
    public List<Show> findByHall_Theater(Theater theater);
}
