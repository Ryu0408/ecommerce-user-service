// ecommerce-user-service/src/main/java/com/ryu/ecommerce/user/repository/UserRepository.java
package com.ryu.ecommerce.user.repository;

import com.ryu.ecommerce.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}
