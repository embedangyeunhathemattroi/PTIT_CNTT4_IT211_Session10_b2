package com.example.javawebservice_ss10_b2.repository;

import com.example.javawebservice_ss10_b2.model.enity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
