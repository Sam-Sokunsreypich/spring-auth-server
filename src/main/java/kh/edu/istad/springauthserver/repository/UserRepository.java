package kh.edu.istad.springauthserver.repository;

import kh.edu.istad.springauthserver.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

        Optional<User> findByUuid (String uuid);

        Optional<User> findByUsername(String username);

        Optional<User> findByEmail(String email);

        boolean existsByUsername(String username);
        boolean existsByEmail(String email);

}
