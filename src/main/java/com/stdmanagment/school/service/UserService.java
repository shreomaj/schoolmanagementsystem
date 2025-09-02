package com.stdmanagment.school.service;

import java.util.List;
import com.stdmanagment.school.dto.UserDto;
import com.stdmanagment.school.dto.UserRegistrationDTO;
import com.stdmanagment.school.entity.Role;

public interface UserService {
	UserDto createUser(String email, String password, Role role);
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
    List<UserDto> getAllUsers();
    void disableUser(Long id);
    public UserDto registerUser(UserRegistrationDTO dto);

}
