package com.familybank.familybankbackend.util;

import java.util.Random;

public class AccountNumberGenerator {

    private static final Random random =
            new Random();

    public static String generate() {

        StringBuilder accountNumber =
                new StringBuilder();

        // First digit: 1-9 only
        accountNumber.append(
                random.nextInt(9) + 1
        );

        // Remaining 15 digits: 0-9
        for (int i = 1; i < 16; i++) {

            accountNumber.append(
                    random.nextInt(10)
            );
        }

        return accountNumber.toString();
    }
}