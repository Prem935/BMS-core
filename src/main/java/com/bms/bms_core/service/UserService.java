package com.bms.bms_core.service;

import com.bms.bms_core.dto.LoginRequestDto;
import com.bms.bms_core.dto.LoginResponseDto;
import com.bms.bms_core.dto.UserCreateRequest;
import com.bms.bms_core.enums.UserType;
import com.bms.bms_core.exceptions.InvalidCredentialsException;
import com.bms.bms_core.exceptions.UserNotFoundException;
import com.bms.bms_core.factory.user.CustomerFactory;
import com.bms.bms_core.factory.user.TheaterOwnerFactory;
import com.bms.bms_core.models.Customer;
import com.bms.bms_core.models.Location;
import com.bms.bms_core.models.TheaterOwner;
import com.bms.bms_core.models.User;
import com.bms.bms_core.repositories.CustomerRepository;
import com.bms.bms_core.repositories.TheaterOwnerRepository;
import com.bms.bms_core.repositories.UserRepository;
import com.bms.bms_core.utilities.PasswordUtility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class UserService {
    @Autowired
    CustomerFactory customerFactory;
    @Autowired
    TheaterOwnerFactory theaterOwnerFactory;
    @Autowired
    LocationService locationService;
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    TheaterOwnerRepository theaterOwnerRepository;
    @Autowired
    UserRepository userRepository;

    public User createUser(UserCreateRequest userCreateRequest){
        Location location = userCreateRequest.getLocation();
        location = locationService.createLocation(location);

        if(userCreateRequest.getUserType().equals(UserType.CUSTOMER)){
            Customer customer = customerFactory.createUser(userCreateRequest);
            customer.setLocation(location);
            return customerRepository.save(customer);
        }else{
            TheaterOwner theaterOwner = theaterOwnerFactory.createUser(userCreateRequest);
            theaterOwner.setLocation(location);
            return theaterOwnerRepository.save(theaterOwner);
        }
    }

    public Customer getCustomerBySysId(UUID sysId){
        Optional<Customer> customer = customerRepository.findById(sysId);
        if(customer.isEmpty()){
            log.error("[UserService]: Customer with sysId {} not found in system.", sysId.toString());
            throw new UserNotFoundException(String.format("Customer with sysId %s not found in system.", sysId.toString()));
        }
        return customer.get();
    }

    public TheaterOwner getTheaterOwnerBySysId(UUID sysId){
        Optional<TheaterOwner> theaterOwner = theaterOwnerRepository.findById(sysId);
        if(theaterOwner.isEmpty()){
            log.error("[UserService]: TheaterOwner with sysId {} not found in system.", sysId.toString());
            throw new UserNotFoundException(String.format("TheaterOwner with sysId %s not found in system.", sysId.toString()));
        }
        return theaterOwner.get();
    }

    public User getUserByEmail(String email){
        Optional<User> user = userRepository.findByEmail(email);
        return user.orElse(null);
    }

    public LoginResponseDto loginUser(LoginRequestDto loginRequestDto){
        String email = loginRequestDto.getEmail();
        User user = userRepository.findByEmail(email).orElseThrow(() -> {
            return new IndexOutOfBoundsException(String.format("User with email %s does not exist", email));
        });
        String hashPassword = user.getPassword();
        boolean res = PasswordUtility.checkPassword(loginRequestDto.getPassword(), hashPassword);
        if(!res) throw new InvalidCredentialsException(String.format("Invalid Password Entered", email));

        return LoginResponseDto.builder()
                .theaterOwner(theaterOwnerRepository.findById(user.getSysId()).orElse(null))
                .customer(customerRepository.findById(user.getSysId()).orElse(null))
                .token(null)
                .build();
    }
}
