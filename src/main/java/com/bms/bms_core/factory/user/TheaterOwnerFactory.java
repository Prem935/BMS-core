package com.bms.bms_core.factory.user;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.dto.UserCreateRequest;
import com.bms.bms_core.enums.PreferredLanguage;
import com.bms.bms_core.enums.UserType;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.utilities.CommonUtility;
import com.bms.bms_core.utilities.PasswordUtility;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TheaterOwnerFactory implements UserFactory{
    @Override
    public UserType getUsertype() {
        return UserType.THEATER_OWNER;
    }

    public TheaterOwner createUser(UserCreateRequest userCreateRequest) {
        return TheaterOwner.builder()
                .panCard(userCreateRequest.getPanCard())
                .email(userCreateRequest.getEmail())
                .contact(userCreateRequest.getContact())
                .businessRegistrationId(userCreateRequest.getBusinessRegistrationId())
                .fullName(userCreateRequest.getFullName())
                .gstNumber(userCreateRequest.getGstNumber())
                .password(PasswordUtility.encryptPassword(userCreateRequest.getPassword()))
                .Id(CommonUtility.generateUserId(Constants.theaterOwnweEntityName))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .createdBy(Constants.systemName)
                .updatedBy(Constants.systemName)
                .preferredLanguage(PreferredLanguage.ENGLISH)
                .build();
    }
}
