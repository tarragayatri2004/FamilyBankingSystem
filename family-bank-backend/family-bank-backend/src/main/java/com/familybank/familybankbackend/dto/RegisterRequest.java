package com.familybank.familybankbackend.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String familyHeadName;

    private String mobileNumber;

    private String email;

    private String password;

    private String address;
}