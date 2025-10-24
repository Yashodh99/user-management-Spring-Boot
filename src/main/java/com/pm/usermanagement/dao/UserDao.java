package com.pm.usermanagement.dao;

import com.pm.usermanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao extends JpaRepository<User,Integer> {

   @Query(value= "SELECT * FROM User WHERE id = ?1", nativeQuery = true)
    User getUsersById(Integer userId);

}
