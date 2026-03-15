package it.ICasiDUso.mechanical.helper;

import java.util.Objects;

public class PhoneNumberValidator {
    public static void validatePhoneNumber(String phoneNumber) {
        Objects.requireNonNull(phoneNumber, "Phone number is required");

        if (!phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must contain exactly 10 digits");
        }
    }
}
