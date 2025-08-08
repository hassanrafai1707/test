package com.example.demo.Service;

import com.example.demo.Domain.User;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    UserRepository userRepository;
    public User saveUser(User user){
    if (userRepository.existByEmail(userRepository.findByEmail(user.getUserEmail()))){
        throw new RuntimeException("Email already taken");
    }
    else {
        userRepository.save(user);
    }
    return user;
    }
}
