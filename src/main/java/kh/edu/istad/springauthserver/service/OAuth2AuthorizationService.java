package kh.edu.istad.springauthserver.service;

import org.springframework.lang.Nullable;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;

public interface OAuth2AuthorizationService {
    void save(OAuth2Authorization authorization);

    void remove(OAuth2Authorization authorization);

    @Nullable
    OAuth2Authorization findById(String id);

    @Nullable
    OAuth2Authorization findByToken(String token, @Nullable OAuth2TokenType tokenType);
}

