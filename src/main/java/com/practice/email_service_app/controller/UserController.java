package com.practice.email_service_app.controller;

import com.practice.email_service_app.dto.UserDto;
import com.practice.email_service_app.producer.UserProducer;
import com.practice.email_service_app.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    private UserService userService;
    private UserProducer userProducer;

    public UserController(UserService userService, UserProducer userProducer) {
        this.userService = userService;
        this.userProducer = userProducer;
    }

    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserDto savedUser = userService.createUser(userDto);

        userProducer.createMessage(userDto);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable("id") Long userId) {
        UserDto foundUser = userService.getUser(userId);

        userProducer.getMessage(foundUser);

        return ResponseEntity.ok(foundUser);
    }

    @GetMapping("")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> userDtoList = userService.getAllUsers();

        userProducer.getAllMessage(userDtoList);

        return ResponseEntity.ok(userDtoList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserDto> deleteUser(@PathVariable("id") Long userId) {
        UserDto deletedUserDto = userService.deleteUser(userId);

        userProducer.deleteMessage(deletedUserDto);

        return ResponseEntity.ok(deletedUserDto);
    }
}
