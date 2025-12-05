package kh.edu.istad.springauthserver.dto;

import java.util.List;

public record UserRequest(
        String username,
        String email,
        String password,
        String givenName,
        String familyName,
        List<String> roles
) {
}
