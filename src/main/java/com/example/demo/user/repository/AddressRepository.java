package com.example.demo.user.repository;

import com.example.demo.user.entity.Address;
import com.example.demo.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {

    // Ordena por createdAt descendente (útil para mostrar primero la más reciente)
    List<Address> findByUserOrderByCreatedAtDesc(User user);

    // (Opcional) misma consulta pero recibiendo solo el id
    List<Address> findByUserIdOrderByCreatedAtDesc(Long userId);
}

