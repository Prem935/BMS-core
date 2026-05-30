package com.bms.bms_core.factory.user;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.dto.UserCreateRequest;
import com.bms.bms_core.enums.PreferredLanguage;
import com.bms.bms_core.enums.UserType;
import com.bms.bms_core.models.Customer;
import com.bms.bms_core.utilities.CommonUtility;
import com.bms.bms_core.utilities.PasswordUtility;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CustomerFactory implements UserFactory{
    @Override
    public UserType getUsertype() {
        return UserType.CUSTOMER;
    }

    public Customer createUser(UserCreateRequest userCreateRequest) {

        return Customer.builder()
                .email(userCreateRequest.getEmail())
                .contact(userCreateRequest.getContact())
                .fullName(userCreateRequest.getFullName())
                .password(PasswordUtility.encryptPassword(userCreateRequest.getPassword()))
                .Id(CommonUtility.generateUserId(Constants.customerEntityName))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .createdBy(Constants.systemName)
                .updatedBy(Constants.systemName)
                .preferredLanguage(PreferredLanguage.ENGLISH)
                .build();
    }
}
