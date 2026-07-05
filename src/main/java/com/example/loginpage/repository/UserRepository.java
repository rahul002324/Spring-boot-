package com.example.loginpage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.loginpage.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{

    User findByUsernameAndPassword(String username,String password);

}