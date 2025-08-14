package com.paras.FirstProject.service;

import com.paras.FirstProject.Model.users;
//import com.paras.FirstProject.Repository.Repo;
import com.paras.FirstProject.Repository.Repo1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService
{
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    Repo1 repo1;

    public List<users> getallusers()
    {
        return  repo1.findAll();

    }

    public users adduser(users user)
    {
        BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
        user.setPassword(encoder.encode(user.getPassword()));
        return repo1.save(user);
    }

    public String login(users user)
    {
        Authentication authentication =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if (authentication.isAuthenticated())
        {
            return "sucess";
        }
        else {
            return "fail";
        }

    }
}
