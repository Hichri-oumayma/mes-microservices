package com.agriculteur.service.DTO;

public class TestDTO {
    private String message;

    public TestDTO() {}

    public TestDTO(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
