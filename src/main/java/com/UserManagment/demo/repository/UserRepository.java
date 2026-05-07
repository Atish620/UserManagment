package com.UserManagment.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.UserManagment.demo.entity.User;


public interface UserRepository extends JpaRepository<User, Long>{

}
