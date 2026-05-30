package com.bms.bms_core.factory.user;

import com.bms.bms_core.dto.UserCreateRequest;
import com.bms.bms_core.enums.UserType;
import com.bms.bms_core.models.User;

public interface UserFactory {
    public UserType getUsertype();
    public User createUser(UserCreateRequest userCreateRequest);
}
