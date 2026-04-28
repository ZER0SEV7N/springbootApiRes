package com.techstore.spring.DTO;

public class response<T> {
    private Boolean success;
    private T data;
    private String message;

    

    public response(Boolean success, T data, String message) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
