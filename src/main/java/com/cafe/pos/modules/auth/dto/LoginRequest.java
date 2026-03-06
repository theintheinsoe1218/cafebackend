package com.cafe.pos.modules.auth.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String tenantId;
    private String username;
    private String password;
}
