package com.familybank.familybankbackend.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String familyAccountNumber;

    private String password;
}
