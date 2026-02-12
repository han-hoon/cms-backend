package com.cms.repository;

import com.cms.entity.User;
import com.cms.enums.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    Page<User> findByRole(UserRole role, Pageable pageable);

    Page<User> findByNameContaining(String name, Pageable pageable);
}
