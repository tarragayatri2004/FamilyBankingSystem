package com.familybank.familybankbackend.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "families")
public class Family {

    @Id
    private String id;

    private String familyAccountNumber;

    private String familyHeadName;

    private String mobileNumber;

    private String email;

    private String password;

    private String address;

    private LocalDateTime createdDate;
}