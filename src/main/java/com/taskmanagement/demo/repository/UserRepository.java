package com.taskmanagement.demo.repository;

import com.taskmanagement.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
