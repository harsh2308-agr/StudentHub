package com.student.Student.dto;

public class ApiResponseDTO<T> {
    private String message;
    private T data;

    public ApiResponseDTO(String message, T data) {
        this.message = message;
        this.data = data;
    }

    public String getMessage() {
        return this.message;
    }

    public T getData() {
        return this.data;
    }
}
