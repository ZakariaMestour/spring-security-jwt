package poo.backenduserauth.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import poo.backenduserauth.entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String > {
    Optional<User> findByEmail(String email);
}
