package com.bms.bms_core.dto;

import com.bms.bms_core.models.Customer;
import com.bms.bms_core.models.TheaterOwner;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDto {
    String token;
    TheaterOwner theaterOwner;
    Customer customer;

}
