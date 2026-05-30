package com.bms.bms_core.dto;

import com.bms.bms_core.enums.UserType;
import com.bms.bms_core.models.Location;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreateRequest {
    private String fullName;
    private String email;
    private String password;
    private String contact;
    private Location location;
    private String panCard;
    private String businessRegistrationId;
    private String gstNumber;
    private UserType userType;
}
