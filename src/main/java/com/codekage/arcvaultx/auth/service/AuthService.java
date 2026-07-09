package com.codekage.arcvaultx.auth.service;

import com.codekage.arcvaultx.auth.DTO.RegisterRequest;
import com.codekage.arcvaultx.user.entity.UserProfile;
import com.codekage.arcvaultx.user.repository.UserProfileRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    private UserProfileRepository userRepository;

    public String register(RegisterRequest registerRequest){
        boolean usrmail = userRepository.existsByEmail(registerRequest.getEmail());
        boolean usrNm = userRepository.existsByUserName(registerRequest.getUserName());
        if(!usrmail && !usrNm){
            UserProfile user = new UserProfile();
            user.setEmail(registerRequest.getEmail());
            user.setUserName(registerRequest.getUserName());
            user.setPassword(registerRequest.getPassword());
            userRepository.save(user);
            return "User registered successfully";
        }else{
            return "UserName or Email already exists";
        }
    }
}
