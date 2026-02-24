package com.placement.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.management.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByNameAndPassword(String name, String password);

}


