package com.example.ecomuserservice.Service;

import com.example.ecomuserservice.Exceptions.UserAlreadyPresent;
import com.example.ecomuserservice.Exceptions.UserFailedToDelete;
import com.example.ecomuserservice.Exceptions.UserNotPresentException;
import com.example.ecomuserservice.Model.User;
import com.example.ecomuserservice.Repository.UserRepository;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(value = "users", key = "#id")
    public User getUser(int id){

        User user = userRepository.findById(id);

        if(user == null){
            throw new UserNotPresentException();
        }

        return user;
    }

    public int getAllUsers(){

        List<User> list = userRepository.findAll();

        return list.size();
    }

    public Page<User> getSortedAllUsers(int pageNumber, int pageSize){
        Page<User> sortedUser = userRepository.findAll(PageRequest.of(pageNumber, pageSize));
        return sortedUser;
    }

    public User createUser(User user){
        User newUser = userRepository.findByUsername(user.getUsername());

        if(newUser != null){
            throw new UserAlreadyPresent("User already exists");
        }

        User createdUser = new User();

        createdUser.setUsername(user.getUsername());
        createdUser.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));

        return userRepository.save(createdUser);
    }

    @CachePut(value = "users", key = "#item.id")
    @Transactional
    public User updateUser(User user){
        return userRepository.save(user);
    }

    @CacheEvict(value = "users", key = "#id")
    @Transactional
    public String deleteUser(int id){
        try{
            userRepository.deleteById(id);
            return "User deleted";
        }catch(Exception e){
            throw new UserFailedToDelete(e.getMessage());
        }
    }
}
