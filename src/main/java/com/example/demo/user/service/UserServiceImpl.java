package com.example.demo.user.service;

import com.example.demo.user.dto.*;
import com.example.demo.user.entity.*;
import com.example.demo.user.repository.*;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final AddressRepository addressRepo;

    private UserResponseDTO map(User u) {
        return UserResponseDTO.builder()
                .id(u.getId())
                .firstName(u.getFirstName())
                .lastName(u.getLastName())
                .email(u.getEmail())
                .phone(u.getPhone())
                .enabled(u.getEnabled())
                .roles(u.getRoles().stream().map(Role::getName).collect(Collectors.toSet()))
                .createdAt(u.getCreatedAt())
                .updatedAt(u.getUpdatedAt())
                .build();
    }

    @Override
    public UserResponseDTO create(UserCreateDTO dto) {
        if (userRepo.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email ya está en uso");

        User u = User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .enabled(dto.getEnabled() == null ? true : dto.getEnabled())
                .passwordHash(dto.getPassword()) // <- SIN encriptar
                .build();

        // Asignar ROLE_USER por defecto si existe
        roleRepo.findByName("ROLE_USER").ifPresent(r -> u.getRoles().add(r));

        return map(userRepo.save(u));
    }

    @Override
    public Page<UserResponseDTO> list(Pageable pageable) {
        return userRepo.findAll(pageable).map(this::map);
    }

    @Override
    public UserResponseDTO get(Long id) {
        return map(userRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado")));
    }

    @Override
    public UserResponseDTO addRole(Long userId, String roleName) {
        User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Role r = roleRepo.findByName(roleName)
                .orElseThrow(() -> new IllegalArgumentException("Rol no existe"));
        u.getRoles().add(r);
        return map(userRepo.save(u));
    }

    @Override
    public UserResponseDTO removeRole(Long userId, String roleName) {
        User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        roleRepo.findByName(roleName).ifPresent(r -> u.getRoles().remove(r));
        return map(userRepo.save(u));
    }

    @Override
    public Address addAddress(Long userId, AddressInput in) {
        User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Address a = Address.builder()
                .user(u)
                .label(in.getLabel())
                .line1(in.getLine1())
                .line2(in.getLine2())
                .city(in.getCity())
                .region(in.getRegion())
                .postalCode(in.getPostalCode())
                .country(in.getCountry())
                .isDefault(Boolean.TRUE.equals(in.getIsDefault()))
                .build();
        return addressRepo.save(a);
    }
    
    @Override
    public List<Address> listAddresses(Long userId) {
        User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        return addressRepo.findByUserOrderByCreatedAtDesc(u);
    }

    @Override
    public Address updateAddress(Long addressId, AddressInput in) {
        Address a = addressRepo.findById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("Dirección no encontrada"));
        a.setLabel(in.getLabel());
        a.setLine1(in.getLine1());
        a.setLine2(in.getLine2());
        a.setCity(in.getCity());
        a.setRegion(in.getRegion());
        a.setPostalCode(in.getPostalCode());
        a.setCountry(in.getCountry());
        a.setIsDefault(Boolean.TRUE.equals(in.getIsDefault()));
        return addressRepo.save(a);
    }

    @Override
    public void deleteAddress(Long addressId) {
        Address a = addressRepo.findById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("Dirección no encontrada"));
        addressRepo.delete(a);
    }

    @Override
    @Transactional
    public Address setDefaultAddress(Long userId, Long addressId) {
        User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Address target = addressRepo.findById(addressId)
                .orElseThrow(() -> new IllegalArgumentException("Dirección no encontrada"));

        if (!target.getUser().getId().equals(u.getId())) {
            throw new IllegalArgumentException("La dirección no pertenece al usuario");
        }

        // Apagar default del resto
        List<Address> all = addressRepo.findByUserOrderByCreatedAtDesc(u);
        for (Address ad : all) {
            if (Boolean.TRUE.equals(ad.getIsDefault())) ad.setIsDefault(false);
        }
        target.setIsDefault(true);
        addressRepo.saveAll(all); // guarda cambios en lote
        return target;
    }
}
