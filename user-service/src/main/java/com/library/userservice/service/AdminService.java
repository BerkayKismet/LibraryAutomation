package com.library.userservice.service;

import com.library.userservice.dto.AdminStatsDTO;
import com.library.userservice.dto.UserDTO;
import com.library.userservice.entity.UserRole;

import java.util.List;

public interface AdminService {
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
    UserDTO updateUserRole(Long id, UserRole role);
    UserDTO enableUser(Long id);
    UserDTO disableUser(Long id);
    UserDTO lockUser(Long id);
    UserDTO unlockUser(Long id);
    AdminStatsDTO getSystemStats();
    List<UserDTO> getUsersByRole(UserRole role);
    List<UserDTO> getUsersByStatus(Boolean enabled);
}
