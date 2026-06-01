package org.anmol.jwtdemo.dto;

import lombok.Data;

@Data
public class RefreshRequest {
    private String refreshToken;
}
