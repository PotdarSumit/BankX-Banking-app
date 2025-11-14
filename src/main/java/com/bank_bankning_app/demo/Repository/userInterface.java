package com.bank_bankning_app.demo.Repository;

import com.bank_bankning_app.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface userInterface extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
