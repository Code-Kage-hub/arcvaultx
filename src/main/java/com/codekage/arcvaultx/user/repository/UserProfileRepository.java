package com.codekage.arcvaultx.user.repository;

import com.codekage.arcvaultx.user.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile,Long> {
    boolean existsByEmail(String email);

    boolean existsByUserName(String userName);

    Optional<UserProfile> findByEmail(String email);
}
