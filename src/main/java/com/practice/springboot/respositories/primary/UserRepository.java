package com.practice.springboot.respositories.primary;

import com.practice.springboot.dao_entities.primary.UserDao;
import com.practice.springboot.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserDao,Long> {

}
