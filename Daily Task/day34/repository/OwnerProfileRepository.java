package com.mangala.auth.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mangala.auth.entity.OwnerProfile;
import com.mangala.auth.enums.VerificationStatus;

@Repository
public interface OwnerProfileRepository
        extends JpaRepository<OwnerProfile, Long> {

    Optional<OwnerProfile> findByUser_UserId(Long userId);

    boolean existsByUser_UserId(Long userId);

    Page<OwnerProfile> findByVerificationStatus(
            VerificationStatus verificationStatus,
            Pageable pageable);

    long countByVerificationStatus(
            VerificationStatus verificationStatus);
}