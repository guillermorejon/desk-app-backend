package com.deskapp.backend.shared.infrastructure.dto;

public class EntityResponse<T> {
	
	private final T data;
    private final String message;
    private final boolean success;

    public EntityResponse(T data, String message, boolean success) {
        this.data = data;
        this.message = message;
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }

}
