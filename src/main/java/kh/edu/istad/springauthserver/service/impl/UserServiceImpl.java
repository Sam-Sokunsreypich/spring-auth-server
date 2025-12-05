package kh.edu.istad.springauthserver.service.impl;


import kh.edu.istad.springauthserver.domain.Role;
import kh.edu.istad.springauthserver.domain.User;
import kh.edu.istad.springauthserver.dto.UserRequest;
import kh.edu.istad.springauthserver.dto.UserResponse;
import kh.edu.istad.springauthserver.repository.RoleRepository;
import kh.edu.istad.springauthserver.repository.UserRepository;
import kh.edu.istad.springauthserver.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        if(userRepository.existsByUsername(userRequest.username()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        if(userRepository.existsByEmail(userRequest.email()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");

        List<Role> roles = new ArrayList<>();

        userRequest.roles().forEach(role -> {
            roles.add(
                    roleRepository.findByRole(role).orElseThrow(
                            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found")
                    )
            );
        });

        User user = User.builder()
                .uuid(UUID.randomUUID().toString())
                .password(passwordEncoder.encode(userRequest.password()))
                .email(userRequest.email())
                .username(userRequest.username())
                .familyName(userRequest.familyName())
                .givenName(userRequest.givenName())
                .isEnabled(true)
                .roles(roles)
                .build();

        user = userRepository.save(user);

        return new UserResponse(
                user.getUuid(),
                user.getUsername(),
                user.getEmail(),
                user.getFamilyName(),
                user.getGivenName(),
                user.getIsEnabled(),
                user.getRoles().stream().map(Role::getRole).toList()
        );
    }

    @Override
    public void disableUser(String uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        );
        user.setIsEnabled(false);
        userRepository.save(user);
    }

    @Override
    public void enableUser(String uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        );
        user.setIsEnabled(true);
        userRepository.save(user);
    }
}
