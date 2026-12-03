package com.studyplatform.user.service;

import com.studyplatform.user.entity.User;
import com.studyplatform.user.repository.UserRepository;
import com.studyplatform.user.dto.UserCreateRequest;
import com.studyplatform.user.dto.UserResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service 
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional 
    public UserResponse createUser(UserCreateRequest request) {
        if(userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }
        String passwordHash = passwordEncoder.encode(request.password());

        User user = new User(request.email(),passwordHash, request.nickname());

        User saveduser = userRepository.save(user);

        return UserResponse.from(saveduser);
    }

    @Transactional (readOnly = true)
    public UserResponse getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 회원입니다."));
        return UserResponse.from(user);
    }
}
