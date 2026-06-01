package org.anmol.jwtdemo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class BlacklistedToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 1000)
    private String token;
}
