package com.pm.usermanagement.service;


import com.pm.usermanagement.dao.UserDao;
import com.pm.usermanagement.dto.UserDTO;
import com.pm.usermanagement.model.User;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private ModelMapper modelMapper;

    public List<UserDTO> getAllUsers(){
        List<User>userList = userDao.findAll();
        return modelMapper.map(userList,new TypeToken<List<UserDTO>>(){}.getType());
    }

    public UserDTO addUser(UserDTO userDTO){
        userDao.save(modelMapper.map(userDTO,User.class));
        return userDTO;
    }

    public UserDTO updateUser(UserDTO userDTO){
        userDao.save(modelMapper.map(userDTO,User.class));
        return userDTO;
    }


    public String deleteUser(Integer userId){
       userDao.deleteById(userId);
        return "User deleted";
    }

    public UserDTO getUserById(Integer userId){
        User user = userDao.getUsersById(userId);
        return modelMapper.map(user,UserDTO.class);
    }


}
