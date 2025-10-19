package com.library.userservice.service.impl;

import com.library.userservice.dto.AdminStatsDTO;
import com.library.userservice.dto.UserDTO;
import com.library.userservice.entity.User;
import com.library.userservice.entity.UserRole;
import com.library.userservice.repository.UserRepository;
import com.library.userservice.service.AdminService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));
        return convertToDTO(user);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        existingUser.setFirstName(userDTO.getFirstName());
        existingUser.setLastName(userDTO.getLastName());
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setRole(userDTO.getRole());
        existingUser.setEnabled(userDTO.getEnabled());
        existingUser.setAccountNonLocked(userDTO.getAccountNonLocked());

        User updatedUser = userRepository.save(existingUser);
        log.info("Kullanıcı güncellendi: {}", updatedUser.getEmail());
        return convertToDTO(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("Kullanıcı bulunamadı: " + id);
        }
        userRepository.deleteById(id);
        log.info("Kullanıcı silindi: ID {}", id);
    }

    @Override
    public UserDTO updateUserRole(Long id, UserRole role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        user.setRole(role);
        User updatedUser = userRepository.save(user);
        log.info("Kullanıcı rolü güncellendi: {} -> {}", user.getEmail(), role);
        return convertToDTO(updatedUser);
    }

    @Override
    public UserDTO enableUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        user.setEnabled(true);
        User updatedUser = userRepository.save(user);
        log.info("Kullanıcı aktifleştirildi: {}", user.getEmail());
        return convertToDTO(updatedUser);
    }

    @Override
    public UserDTO disableUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        user.setEnabled(false);
        User updatedUser = userRepository.save(user);
        log.info("Kullanıcı deaktifleştirildi: {}", user.getEmail());
        return convertToDTO(updatedUser);
    }

    @Override
    public UserDTO lockUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        user.setAccountNonLocked(false);
        User updatedUser = userRepository.save(user);
        log.info("Kullanıcı hesabı kilitlendi: {}", user.getEmail());
        return convertToDTO(updatedUser);
    }

    @Override
    public UserDTO unlockUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kullanıcı bulunamadı: " + id));

        user.setAccountNonLocked(true);
        User updatedUser = userRepository.save(user);
        log.info("Kullanıcı hesabı kilidi açıldı: {}", user.getEmail());
        return convertToDTO(updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminStatsDTO getSystemStats() {
        // Bu metod diğer servislerden veri alacak şekilde genişletilebilir
        return AdminStatsDTO.builder()
                .totalUsers(userRepository.count())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getUsersByRole(UserRole role) {
        return userRepository.findByRole(role).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getUsersByStatus(Boolean enabled) {
        return userRepository.findByEnabled(enabled).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .accountNonLocked(user.getAccountNonLocked())
                .createdAt(user.getCreatedAt())
                .lastLoginAt(user.getLastLoginAt())
                .build();
    }
}
