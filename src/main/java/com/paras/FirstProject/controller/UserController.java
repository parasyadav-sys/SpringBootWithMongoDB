package com.paras.FirstProject.controller;

import com.paras.FirstProject.Model.users;
import com.paras.FirstProject.Repository.Repo;
import com.paras.FirstProject.service.UsersService;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Tag(name = "Users" ,description = "UsersAPI")
public class UserController
{
    @Autowired
    UsersService usersService;
    @GetMapping("/user")
    public List<users> getalluser()
    {
        return usersService.getallusers();
    }
    @PostMapping("/register")
    public users adduser(@RequestBody users user)
    {
        return usersService.adduser(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody users user)
    {
        return usersService.login(user);
    }

}
