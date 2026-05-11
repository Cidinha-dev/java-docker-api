package com.fernanda.backend.dto;

// Classe usada para entrada e saída da API
public class UserDTO {

    // Dados que a API irá expor
    private String name;
    private String email;

    // Construtor vazio
    public UserDTO() {
    }

    // Construtor completo
    public UserDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getter do nome
    public String getName() {
        return name;
    }

    // Setter do nome
    public void setName(String name) {
        this.name = name;
    }

    // Getter do email
    public String getEmail() {
        return email;
    }

    // Setter do email
    public void setEmail(String email) {
        this.email = email;
    }
}