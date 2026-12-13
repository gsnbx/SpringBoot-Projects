package com.gsn.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gsn.usermanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
