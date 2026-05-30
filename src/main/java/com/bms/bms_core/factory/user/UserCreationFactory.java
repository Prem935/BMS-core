//package com.bms.bms_core.factory.user;
//
//import com.bms.bms_core.dto.UserCreateRequest;
//import com.bms.bms_core.enums.UserType;
//import com.bms.bms_core.models.User;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Map;
//
//@Component
//@Slf4j
//public class UserCreationFactory {
//    public Map<UserType, UserFactory> factories;
//
//    public UserCreationFactory(List<UserFactory> factoryList){
//        for(UserFactory userFactory : factoryList){
//            UserType userType = userFactory.getUsertype();
//            factories.put(userType, userFactory);
//        }
//        log.info("Setup for all the user factory is done");
//    }
//
//    public User createUser(UserCreateRequest userCreateRequest){
//        UserFactory userFactory = factories.get(userCreateRequest.getUserType());
//        return userFactory.createUser(userCreateRequest);
//    }
//}
