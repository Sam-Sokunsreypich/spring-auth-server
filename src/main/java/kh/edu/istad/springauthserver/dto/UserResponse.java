package kh.edu.istad.springauthserver.dto;

import java.util.List;

public record UserResponse(
        String uuid,
        String username,
        String email,
        String familyName,
        String givenName,
        Boolean isEnabled,
        List<String> roles
) {
}
