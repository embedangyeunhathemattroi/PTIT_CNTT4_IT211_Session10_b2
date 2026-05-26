package com.example.javawebservice_ss10_b2.repository;

import com.example.javawebservice_ss10_b2.model.enity.UserAccount;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserAccountRepository extends CrudRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}
