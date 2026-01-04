//package com.teluska.SpringSecEx.service;
//
//import com.teluska.SpringSecEx.model.UserPrincipal;
//import com.teluska.SpringSecEx.model.Users;
//import com.teluska.SpringSecEx.repo.UserRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//
//@Service
//public class MyUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private UserRepo repo;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
//
//        Users user=repo.findByUsername(username);
//
//        if(user==null){
//            System.out.println("User not found");
//            throw new UsernameNotFoundException("User not found");
//        }
//        return new UserPrincipal(user);
//    }
//}
