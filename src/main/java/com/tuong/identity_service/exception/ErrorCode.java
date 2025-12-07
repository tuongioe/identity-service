package com.tuong.identity_service.exception;

public enum ErrorCode {
    USER_EXISTED(1001, "User already existed"),
    INVALID_KEY(1005, "Invalid key"),
    USERNAME_INVALID(1003, "Username must be at least 3 characters"),
    PASSWORD_INVALID(1004, "Password must be at least 8 characters long"),
    USER_NOT_EXISTED(1006, "User does not exist"),
    UNAUTHENTICATED(1007, "Unauthenticated");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
