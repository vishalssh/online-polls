package com.onlinepolls.Dao;


import com.onlinepolls.Repository.userRepo;
import com.onlinepolls.entity.User;
import com.onlinepolls.services.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class userDao implements userService {

    @Autowired
    private userRepo ur;

    @Override
    public void register(User user) {

        ur.save(user);

    }
}
