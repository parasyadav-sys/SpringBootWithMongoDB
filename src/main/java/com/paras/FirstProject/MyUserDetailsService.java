package com.paras.FirstProject;

import com.paras.FirstProject.Model.users;
import com.paras.FirstProject.Repository.Repo;
import com.paras.FirstProject.Repository.Repo1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    Repo1 repo1;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      users user= repo1.findByUsername(username);
      System.out.println(user);
      if(user==null)
      {
          throw new UsernameNotFoundException("user not found");
      }
      return new userprinciples(user);


    }
}
