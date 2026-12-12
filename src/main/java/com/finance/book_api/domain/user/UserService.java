package com.finance.book_api.domain.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public UserResponse findOne(Long id) {
        return userRepository.findUserById(id).orElse(null);
    }
    
}
