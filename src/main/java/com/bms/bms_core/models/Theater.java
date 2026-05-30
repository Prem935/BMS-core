package com.bms.bms_core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "theaters")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Theater extends GlobalRecords {
    private String theaterName;
    @OneToOne
    private Location location;
    @ManyToOne
    private TheaterOwner owner;
}
