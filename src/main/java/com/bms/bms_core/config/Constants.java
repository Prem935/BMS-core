package com.bms.bms_core.config;

import java.time.LocalDateTime;

public class Constants {
    public static final String theaterOwnweEntityName = "THEATER-OWNER";
    public static final String customerEntityName = "CUSTOMER";
    public static final String systemName = "SYSTEM";
    public static final String locationName = "LOCATION";
    public static final String theaterEntityName = "THEATER";
    public static final String hallEntityName = "HALL";
    public static final String hallRowMappingEntityName = "HALL-ROW-MAPPING";
    public static final LocalDateTime worldStartTime = LocalDateTime.of(2020, 1 ,1 ,0 ,0 ,0);
    public static final String showEntityName = "SHOW";
    public static final Integer passwordSaltLength = 12;
}
