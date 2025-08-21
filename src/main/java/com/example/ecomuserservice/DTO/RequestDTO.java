package com.example.ecomuserservice.DTO;

public class RequestDTO {
    private String username;
    private String password;

    public RequestDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public RequestDTO() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
