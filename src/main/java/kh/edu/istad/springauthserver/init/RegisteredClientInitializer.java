package kh.edu.istad.springauthserver.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.springauthserver.domain.Role;
import kh.edu.istad.springauthserver.domain.User;
import kh.edu.istad.springauthserver.repository.JpaRegisteredClientRepository;
import kh.edu.istad.springauthserver.repository.RoleRepository;
import kh.edu.istad.springauthserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


@Component
@RequiredArgsConstructor
@Slf4j
public class RegisteredClientInitializer {

    private final RoleRepository repo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JpaRegisteredClientRepository registeredClientRepository;

    @PostConstruct
    public void init() {
        Logger log = LoggerFactory.getLogger(RegisteredClientInitializer.class);
//        Init role
        Role role = Role.builder()
                .uuid(UUID.randomUUID().toString())
                .role("USER")
                .build();
        repo.save(role);
        log.info("INITIALIZED ROLE : {}", role);

//        Init user

        User user = User.builder()
                .uuid(UUID.randomUUID().toString())
                .roles(List.of(role))
                .email("sreypich@gmail.com")
                .password(passwordEncoder.encode("password"))
                .username("sokunsreypich")
                .familyName("Sam")
                .givenName("Sokunsreypich")
                .isEnabled(true)
                .build();
        log.info("INITIALIZED USER : {}", userRepo.save(user));

//        Init client
        TokenSettings tokenSettings = TokenSettings.builder()
                .accessTokenFormat(OAuth2TokenFormat.SELF_CONTAINED).build();
        if (registeredClientRepository.findByClientId("oidc-client") == null) {
            RegisteredClient defaultClient = RegisteredClient.withId(UUID.randomUUID().toString())
                    .clientId("oidc-client")
                    .clientSecret("secret")
                    .clientName("Default OIDC Client")
                    .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_POST)
                    .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                    .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                    .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                    .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                    .redirectUri("http://localhost:8080/")
                    .postLogoutRedirectUri("http://localhost:8080/")
                    .scope(OidcScopes.OPENID)
                    .clientIdIssuedAt(Instant.now())
                    .tokenSettings(tokenSettings)
                    .clientSettings(ClientSettings.builder().requireAuthorizationConsent(true).requireProofKey(true).build())
                    .build();

            registeredClientRepository.save(defaultClient);
            log.info("INITIALIZED CLIENT : {}", defaultClient);

        }

    }

}

