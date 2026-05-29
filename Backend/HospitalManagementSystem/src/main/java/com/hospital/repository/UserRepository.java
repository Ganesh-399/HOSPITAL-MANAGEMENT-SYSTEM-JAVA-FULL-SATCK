package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.enums.Role;
import com.hospital.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // 🔐 LOGIN / AUTH
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    // 📊 DASHBOARD COUNTS
    long countByRole(Role role);

    // 👑 ADMIN → FETCH USERS BY ROLE
    List<User> findByRole(Role role);

    // ✅ REQUIRED FOR ADMIN EDIT & ENABLE/DISABLE
    Optional<User> findByIdAndRole(Long id, Role role);
}
