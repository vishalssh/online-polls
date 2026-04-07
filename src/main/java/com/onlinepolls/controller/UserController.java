package com.onlinepolls.controller;

import com.onlinepolls.entity.User;
import com.onlinepolls.services.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    userService us;

    @PostMapping("/register")
    public void register(@RequestBody User user) {
        us.register(user);
    }
}
