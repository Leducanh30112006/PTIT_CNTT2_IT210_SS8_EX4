package com.ra.ptit_cntt2_it210_ss8_btvn_ex4;


import jakarta.validation.constraints.NotBlank;

@PasswordMatch
public class UserRegisterDto {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;

    private String confirmPassword;


    public UserRegisterDto() {}

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPass) { this.confirmPassword = confirmPass; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}