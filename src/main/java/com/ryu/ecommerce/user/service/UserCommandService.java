// ecommerce-user-service/src/main/java/com/ryu/ecommerce/user/service/UserCommandService.java
package com.ryu.ecommerce.user.service;

import com.ryu.ecommerce.user.domain.User;
import com.ryu.ecommerce.user.dto.RegisterRequest;
import com.ryu.ecommerce.user.dto.UserResponse;
import com.ryu.ecommerce.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserCommandService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserCommandService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email().toLowerCase()))
            throw new DuplicateEmailException();

        var user = new User();
        user.setName(req.name());
        user.setEmail(req.email().toLowerCase());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setPhone(req.phone());

        var saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getPhone());
    }

    public static class DuplicateEmailException extends RuntimeException {}
}
