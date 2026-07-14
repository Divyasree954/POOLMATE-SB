package org.ethnotech.poolmatesb.Controller;

import org.ethnotech.poolmatesb.Entiity.UserEntity;
import org.ethnotech.poolmatesb.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String register(@RequestBody UserEntity user){
        return service.register(user);
    }
    @PostMapping("/login")
    public UserEntity login(@RequestBody UserEntity user){
        return service.login(user);
    }
}
