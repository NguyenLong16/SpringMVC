package com.example.demo.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @Size(min = 6, message = "Mật khẩu ít nhất phải có 6 ký tự")
    String password;
    @NotBlank(message = "Họ tên không được để trống")
    String fullName;
    private String phone;
    private String address;

    public @NotBlank(message = "Email không được để trống") @Email(message = "Email không hợp lệ") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email không được để trống") @Email(message = "Email không hợp lệ") String email) {
        this.email = email;
    }

    public @Size(min = 6, message = "Mật khẩu ít nhất phải có 6 ký tự") String getPassword() {
        return password;
    }

    public void setPassword(@Size(min = 6, message = "Mật khẩu ít nhất phải có 6 ký tự") String password) {
        this.password = password;
    }

    public @NotBlank(message = "Họ tên không được để trống") String getFullName() {
        return fullName;
    }

    public void setFullName(@NotBlank(message = "Họ tên không được để trống") String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
