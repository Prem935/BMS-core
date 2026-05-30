package com.bms.bms_core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "halls")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Hall extends GlobalRecords{
    private String hallName;
    private int seatCount;
    @ManyToOne
    private Theater theater;
}
