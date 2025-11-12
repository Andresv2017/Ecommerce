package com.example.demo.user.controller;

import com.example.demo.user.dto.AddressInput;
import com.example.demo.user.dto.UserCreateDTO;
import com.example.demo.user.dto.UserResponseDTO;
import com.example.demo.user.entity.Address;
import com.example.demo.user.service.UserService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody UserCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public Page<UserResponseDTO> list(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        return service.list(PageRequest.of(page, size, Sort.by("id").ascending()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    @PostMapping("/{id}/addresses")
    public ResponseEntity<Address> addAddress(@PathVariable Long id,
                                              @Valid @RequestBody AddressInput in) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addAddress(id, in));
    }

    @PostMapping("/{id}/roles/{roleName}")
    public ResponseEntity<UserResponseDTO> addRole(@PathVariable Long id,
                                                   @PathVariable String roleName) {
        return ResponseEntity.ok(service.addRole(id, roleName));
    }

    @DeleteMapping("/{id}/roles/{roleName}")
    public ResponseEntity<UserResponseDTO> removeRole(@PathVariable Long id,
                                                      @PathVariable String roleName) {
        return ResponseEntity.ok(service.removeRole(id, roleName));
    }
    
 // LISTAR direcciones del usuario
    @GetMapping("/{id}/addresses")
    public List<Address> listAddresses(@PathVariable Long id) {
        return service.listAddresses(id);
    }

    // ACTUALIZAR una dirección por id (no necesita el userId en la ruta)
    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<Address> updateAddress(@PathVariable Long addressId,
                                                 @Valid @RequestBody AddressInput in) {
        return ResponseEntity.ok(service.updateAddress(addressId, in));
    }

    // ELIMINAR dirección
    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long addressId) {
        service.deleteAddress(addressId);
        return ResponseEntity.noContent().build();
    }

    // MARCAR como predeterminada (garantiza una sola en true)
    @PostMapping("/{id}/addresses/{addressId}/set-default")
    public ResponseEntity<Address> setDefault(@PathVariable Long id,
                                              @PathVariable Long addressId) {
        return ResponseEntity.ok(service.setDefaultAddress(id, addressId));
    }
}
