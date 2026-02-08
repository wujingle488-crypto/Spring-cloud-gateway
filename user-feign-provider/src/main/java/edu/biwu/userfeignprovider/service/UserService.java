package edu.biwu.userfeignprovider.service;


import edu.biwu.userfeignprovider.mapper.UserMapper;
import edu.biwu.userfeignprovider.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;


    public User queryById(Long id) {
        return userMapper.queryById(id);
    }
}