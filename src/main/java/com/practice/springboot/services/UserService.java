package com.practice.springboot.services;

import com.practice.springboot.dao_entities.primary.UserDao;
import com.practice.springboot.dtos.UserFilterRequest;
import com.practice.springboot.entities.User;
import com.practice.springboot.exceptions.UpdateNotAllowedException;
import com.practice.springboot.exceptions.UserDataNotFoundException;
import com.practice.springboot.respositories.primary.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Cacheable(value = "users")
    public List<UserDao> getUserData(){
        try {
            var res= userRepository.findAll();
            System.out.println("fetched from DB");
            return res;
        }
        catch (Exception e){
            throw new UserDataNotFoundException("user data is not present in DB");
        }
    }

    @Cacheable(value = "users",key = "#id",unless = "#result.age>25")
    public UserDao getUserData(Long id){
            var res= userRepository.findById(id);
            System.out.println("fetched from DB");
            return res.orElseThrow(()->new UserDataNotFoundException("user data is not present in DB"));
    }

    public User updateUserData(String id){
        throw new UpdateNotAllowedException("Updation is not allowed due to maintaince", HttpStatus.NOT_ACCEPTABLE);
    }

    public void createData() {
        List<UserDao> users=List.of(new UserDao("shubham",25),new UserDao("prakash",45));
        userRepository.saveAll(users);
    }

    @CacheEvict(value = "users")
    public void deleteAllUserData() {
        userRepository.deleteAll();
    }

    public List<UserDao> searchUsers(UserFilterRequest userFilterRequest){
        Specification<UserDao> specification=
    }
}
