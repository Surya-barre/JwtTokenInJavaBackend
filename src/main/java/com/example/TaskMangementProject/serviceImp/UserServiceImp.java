package com.example.TaskMangementProject.serviceImp;

import com.example.TaskMangementProject.entity.Users;
import com.example.TaskMangementProject.payload.UserDto;
import com.example.TaskMangementProject.repository.UserRepository;
import com.example.TaskMangementProject.service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;

@Autowired
private PasswordEncoder passwordEncoder;
    @Override
    public UserDto createUser(UserDto userDto) {
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        Users users=userDtoToEntity(userDto);
        Users savedUser=userRepository.save(users);
        return userEntityToDto(savedUser);
    }
    private Users userDtoToEntity(UserDto userDto){
        Users users=new Users();
        users.setName(userDto.getName());
        users.setEmail(userDto.getEmail());
        users.setPassword(userDto.getPassword());
        return users;
    }
    private UserDto userEntityToDto(Users users) {
        UserDto userDto = new UserDto();
        userDto.setId(users.getId());
        userDto.setName(users.getName());
        userDto.setEmail(users.getEmail());
        userDto.setPassword(users.getPassword());
        return userDto;
    }

}
