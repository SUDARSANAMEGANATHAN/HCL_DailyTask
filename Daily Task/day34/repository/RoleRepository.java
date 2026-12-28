package com.mangala.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mangala.auth.entity.Role;
import com.mangala.auth.enums.RoleName;

@Repository
public interface RoleRepository
        extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(RoleName roleName);

}