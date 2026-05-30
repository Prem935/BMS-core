package com.bms.bms_core.repositories;

import com.bms.bms_core.models.TheaterOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TheaterOwnerRepository extends JpaRepository<TheaterOwner, UUID> {
}
