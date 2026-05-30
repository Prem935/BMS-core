package com.bms.bms_core.models;

import com.bms.bms_core.enums.MembershipType;
import com.bms.bms_core.enums.PreferredLanguage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder
@Entity
@Table(name = "customers")
public class Customer extends User{

    private int loyaltyPoints;
    @Enumerated
    private MembershipType membershipType;
}
