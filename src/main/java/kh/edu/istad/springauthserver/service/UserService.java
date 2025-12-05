package kh.edu.istad.springauthserver.service;

import kh.edu.istad.springauthserver.dto.UserRequest;
import kh.edu.istad.springauthserver.dto.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);
    void disableUser(String uuid);
    void enableUser(String uuid);

}