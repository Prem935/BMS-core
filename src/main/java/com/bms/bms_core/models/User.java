package com.bms.bms_core.models;

import com.bms.bms_core.enums.PreferredLanguage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder
@Entity
@Table(name = "users")
public class User extends GlobalRecords{
    private String fullName;
    private String email;
    private String password;
    private String contact;
    @OneToOne
    private Location location;
    @Enumerated
    private PreferredLanguage preferredLanguage;
}
