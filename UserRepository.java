package com.autho.autho.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.autho.autho.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}
