package com.bms.bms_core.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Entity
@Table(name = "theater-owner")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TheaterOwner extends User{
    private String panCard;
    private String businessRegistrationId;
    private String gstNumber;
}
