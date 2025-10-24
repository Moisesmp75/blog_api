package com.acme.blog.shared.interfaces.rest.resources;

import java.time.Instant;

public class ApiResponseResource<T> {
    private final boolean success;
    private final T data;
    private final String message;
    private final String errorCode;
    private final Instant timestamp;

    private ApiResponseResource(boolean success, T data, String message, String errorCode) {
        this.success = success;
        this.data = data;
        this.message = message;
        this.errorCode = errorCode;
        this.timestamp = Instant.now();
    }

    public static <T> ApiResponseResource<T> success(T data, String message) {
        return new ApiResponseResource<>(true, data, message, null);
    }

    public static <T> ApiResponseResource<T> success(T data) {
        return new ApiResponseResource<>(true, data, null, null);
    }

    public static <T> ApiResponseResource<T> failure(String message, String errorCode) {
        return new ApiResponseResource<>(false, null, message, errorCode);
    }

    public static <T> ApiResponseResource<T> failure(String message) {
        return new ApiResponseResource<>(false, null, message, null);
    }

    public boolean isSuccess() { return success; }
    public T getData() { return data; }
    public String getMessage() { return message; }
    public String getErrorCode() { return errorCode; }
    public Instant getTimestamp() { return timestamp; }
}