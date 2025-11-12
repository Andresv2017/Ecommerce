package com.example.demo.user.service;

import com.example.demo.user.dto.*;
import com.example.demo.user.entity.*;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponseDTO create(UserCreateDTO dto);
    Page<UserResponseDTO> list(Pageable pageable);
    UserResponseDTO get(Long id);
    UserResponseDTO addRole(Long userId, String roleName);
    UserResponseDTO removeRole(Long userId, String roleName);
    Address addAddress(Long userId, AddressInput in);
    
    List<Address> listAddresses(Long userId);
    Address updateAddress(Long addressId, AddressInput in);
    void deleteAddress(Long addressId);
    Address setDefaultAddress(Long userId, Long addressId);
}
