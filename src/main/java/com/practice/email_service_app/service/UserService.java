package com.practice.email_service_app.service;

import com.practice.email_service_app.dto.UserDto;
import com.practice.email_service_app.entity.User;

import java.util.List;

public interface UserService {
    public UserDto createUser(UserDto userDto);
    public UserDto getUser(Long id);
    public List<UserDto> getAllUsers();
    public UserDto deleteUser(Long id);
}
