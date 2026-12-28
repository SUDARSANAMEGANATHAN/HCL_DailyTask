package com.mangala.auth.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mangala.auth.entity.User;
import com.mangala.auth.enums.RoleName;
import com.mangala.auth.enums.UserStatus;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByPhone(String phone);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    Page<User> findByRole_RoleName(
            RoleName roleName,
            Pageable pageable);

    Page<User> findByStatus(
            UserStatus status,
            Pageable pageable);

    Page<User> findByRole_RoleNameAndStatus(
            RoleName roleName,
            UserStatus status,
            Pageable pageable);

    long countByRole_RoleName(RoleName roleName);

    long countByStatus(UserStatus status);
}