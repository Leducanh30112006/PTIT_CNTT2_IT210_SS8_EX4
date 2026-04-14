package com.ra.ptit_cntt2_it210_ss8_btvn_ex4;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, UserRegisterDto> {

    @Override
    public boolean isValid(UserRegisterDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        String pass = dto.getPassword();
        String confirmPass = dto.getConfirmPassword();


        if (pass == null) {
            return confirmPass == null;
        }

        return pass.equals(confirmPass);
    }
}