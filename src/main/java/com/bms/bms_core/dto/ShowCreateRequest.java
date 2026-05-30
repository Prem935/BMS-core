package com.bms.bms_core.dto;

import com.bms.bms_core.models.Hall;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShowCreateRequest {
    private String showName;
    private LocalDateTime showStartTime;
    private LocalDateTime showEndTime;
    private String shortDescription;
    private String artist;
}
