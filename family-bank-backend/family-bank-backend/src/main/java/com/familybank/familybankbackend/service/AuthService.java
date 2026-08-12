package com.familybank.familybankbackend.service;

import com.familybank.familybankbackend.dto.LoginRequest;
import com.familybank.familybankbackend.dto.LoginResponse;
import com.familybank.familybankbackend.dto.RegisterRequest;
import com.familybank.familybankbackend.dto.RegisterResponse;
import com.familybank.familybankbackend.entity.Family;
import com.familybank.familybankbackend.repository.FamilyRepository;
import com.familybank.familybankbackend.util.AccountNumberGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final FamilyRepository familyRepository;

    public AuthService(FamilyRepository familyRepository) {
        this.familyRepository = familyRepository;
    }

    public RegisterResponse register(RegisterRequest request) {

        if (request.getFamilyHeadName() == null ||
                request.getFamilyHeadName().trim().isEmpty()) {

            throw new RuntimeException(
                    "Family Head Name is required");
        }

        if (request.getMobileNumber() == null ||
                request.getMobileNumber().trim().isEmpty()) {

            throw new RuntimeException(
                    "Mobile Number is required");
        }

        if (!request.getMobileNumber().matches("\\d{10}")) {

            throw new RuntimeException(
                    "Mobile Number must contain exactly 10 digits");
        }

        if (request.getEmail() == null ||
                request.getEmail().trim().isEmpty()) {

            throw new RuntimeException(
                    "Email is required");
        }

        if (request.getPassword() == null ||
                request.getPassword().trim().isEmpty()) {

            throw new RuntimeException(
                    "Password is required");
        }

        if (request.getPassword().length() < 6) {

            throw new RuntimeException(
                    "Password must contain at least 6 characters");
        }

        if (request.getAddress() == null ||
                request.getAddress().trim().isEmpty()) {

            throw new RuntimeException(
                    "Address is required");
        }

        if (familyRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email Already Registered");
        }

        if (familyRepository.existsByMobileNumber(
                request.getMobileNumber())) {

            throw new RuntimeException(
                    "Mobile Number Already Registered");
        }

        String accountNumber;

        do {

            accountNumber =
                    AccountNumberGenerator.generate();

        } while (familyRepository
                .existsByFamilyAccountNumber(
                        accountNumber));

        Family family = new Family();

        family.setFamilyHeadName(
                request.getFamilyHeadName());

        family.setMobileNumber(
                request.getMobileNumber());

        family.setEmail(
                request.getEmail());

        family.setPassword(
                request.getPassword());

        family.setAddress(
                request.getAddress());

        family.setFamilyAccountNumber(
                accountNumber);

        family.setCreatedDate(
                LocalDateTime.now());

        familyRepository.save(family);

        return new RegisterResponse(
                "Registration Successful",
                accountNumber
        );
    }

    public LoginResponse login(LoginRequest request) {

        if (request.getFamilyAccountNumber() == null ||
                request.getFamilyAccountNumber().trim().isEmpty()) {

            throw new RuntimeException(
                    "Family Account Number is required");
        }

        if (request.getPassword() == null ||
                request.getPassword().trim().isEmpty()) {

            throw new RuntimeException(
                    "Password is required");
        }

        Family family =
                familyRepository.findByFamilyAccountNumber(
                        request.getFamilyAccountNumber());

        if (family == null) {

            throw new RuntimeException(
                    "Family Account Not Found");
        }

        if (!family.getPassword()
                .equals(request.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        return new LoginResponse(
                "Login Successful"
        );
    }
}