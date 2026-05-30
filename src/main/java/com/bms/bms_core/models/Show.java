package com.bms.bms_core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "shows")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Show extends GlobalRecords {
    private String showName;
    @ManyToOne
    private Hall hall;
    private LocalDateTime showStartTime;
    private LocalDateTime showEndTime;
    private String shortDescription;
    private String artist;
    private Long showStartTimeInSeconds;
    private Long showEndTimeInSeconds;
}
