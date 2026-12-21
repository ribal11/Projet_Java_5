package com.example.projet_java_5.DTO.Suppliers;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class SupplierRequestDTO {

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    private String name;

    @Email(message = "L'email n'est pas valide")
    private String email;

    private String phone;

    public SupplierRequestDTO() {
    }

    public SupplierRequestDTO(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
