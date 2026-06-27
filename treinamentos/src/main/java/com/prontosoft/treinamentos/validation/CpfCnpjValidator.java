package com.prontosoft.treinamentos.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CpfCnpjValidator implements ConstraintValidator<ValidCpfCnpj, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) return true;
        String digits = value.replaceAll("\\D", "");
        return switch (digits.length()) {
            case 11 -> isValidCpf(digits);
            case 14 -> isValidCnpj(digits);
            default -> false;
        };
    }

    private boolean isValidCpf(String d) {
        if (d.chars().distinct().count() == 1) return false;

        int sum = 0;
        for (int i = 0; i < 9; i++) sum += (d.charAt(i) - '0') * (10 - i);
        int first = 11 - (sum % 11);
        if (first >= 10) first = 0;
        if (first != (d.charAt(9) - '0')) return false;

        sum = 0;
        for (int i = 0; i < 10; i++) sum += (d.charAt(i) - '0') * (11 - i);
        int second = 11 - (sum % 11);
        if (second >= 10) second = 0;
        return second == (d.charAt(10) - '0');
    }

    private boolean isValidCnpj(String d) {
        if (d.chars().distinct().count() == 1) return false;

        int[] w1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int sum = 0;
        for (int i = 0; i < 12; i++) sum += (d.charAt(i) - '0') * w1[i];
        int first = 11 - (sum % 11);
        if (first >= 10) first = 0;
        if (first != (d.charAt(12) - '0')) return false;

        int[] w2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        sum = 0;
        for (int i = 0; i < 13; i++) sum += (d.charAt(i) - '0') * w2[i];
        int second = 11 - (sum % 11);
        if (second >= 10) second = 0;
        return second == (d.charAt(13) - '0');
    }
}
