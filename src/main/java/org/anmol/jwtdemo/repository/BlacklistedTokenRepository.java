package org.anmol.jwtdemo.repository;

import org.anmol.jwtdemo.entity.BlacklistedToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlacklistedTokenRepository extends JpaRepository<BlacklistedToken,Integer> {
    boolean existsByToken(String token);
}
