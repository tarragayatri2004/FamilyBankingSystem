package com.familybank.familybankbackend.repository;

import com.familybank.familybankbackend.entity.Family;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FamilyRepository
        extends MongoRepository<Family, String> {

    boolean existsByFamilyAccountNumber(
            String familyAccountNumber);

    Family findByFamilyAccountNumber(
            String familyAccountNumber);

    boolean existsByEmail(
            String email);

    boolean existsByMobileNumber(
            String mobileNumber);
}