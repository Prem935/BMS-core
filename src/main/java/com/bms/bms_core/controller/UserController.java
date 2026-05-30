package com.bms.bms_core.controller;

import com.bms.bms_core.dto.LoginRequestDto;
import com.bms.bms_core.dto.LoginResponseDto;
import com.bms.bms_core.dto.UserCreateRequest;
import com.bms.bms_core.models.User;
import com.bms.bms_core.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/user/register")
    public ResponseEntity<User> registerUser(@RequestBody UserCreateRequest userCreateRequest){
        User user = userService.createUser(userCreateRequest);
        return new ResponseEntity<>(user ,HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto loginResponseDto = userService.loginUser(loginRequestDto);
        return new ResponseEntity<>(loginResponseDto, HttpStatus.OK);
    }
}
