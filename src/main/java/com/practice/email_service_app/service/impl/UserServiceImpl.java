package com.practice.email_service_app.service.impl;

import com.practice.email_service_app.dto.UserDto;
import com.practice.email_service_app.entity.User;
import com.practice.email_service_app.exception.ItemNotFoundException;
import com.practice.email_service_app.repository.UserRepository;
import com.practice.email_service_app.service.UserService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
    private ModelMapper modelMapper;
    private UserRepository userRepository;

    public UserServiceImpl(ModelMapper modelMapper, UserRepository userRepository) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;

    }

    @Override
    public UserDto createUser(UserDto userDto) {
        LOGGER.info(String.format("Mapping userDto to a User instance."));
        User user = modelMapper.map(userDto, User.class);

        LOGGER.info(String.format("Attempting to add the User instance to the database."));
        User createdUser = userRepository.save(user);

        LOGGER.info(String.format("Mapping the user object to a UserDto instance and returning it."));
        return modelMapper.map(createdUser, UserDto.class);
    }

    @Override
    public UserDto getUser(Long id) {
        LOGGER.info(String.format("Attempting to find user with id: %d", id));
        User user = userRepository.findById(id).orElseThrow(() -> {
            return new ItemNotFoundException("User does not exist.");
        });
        LOGGER.info(String.format("User with id %d found -> %s", id, user.toString()));

        LOGGER.info(String.format("Mapping the user object to a UserDto instance and returning it."));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        LOGGER.info("Retrieving all users.");
        List<User> users = userRepository.findAll();

        LOGGER.info("Mapping all users to UserDto entities and returning them.");
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }

    @Override
    public UserDto deleteUser(Long id) {
        LOGGER.info(String.format("Attempting to find user with id: %d", id));
        User user = userRepository.findById(id).orElseThrow(() -> {
            return new ItemNotFoundException("User not found.");
        });
        LOGGER.info(String.format("User with id %d found -> %s", id, user.toString()));

        LOGGER.info("Mapping the user object to UserDto instance.");
        UserDto deletedUser = modelMapper.map(user, UserDto.class);

        LOGGER.info(String.format("Deleting user -> %s", user.toString()));
        userRepository.delete(user);

        return deletedUser;
    }


}
