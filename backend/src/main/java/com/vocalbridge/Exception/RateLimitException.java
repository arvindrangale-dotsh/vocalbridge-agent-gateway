package com.vocalbridge.Exception;

public class RateLimitException extends RuntimeException {

    private final int retryAfterMs;

    public RateLimitException(String message, int retryAfterMs) {
        super(message);
        this.retryAfterMs = retryAfterMs;
    }

    public int getRetryAfterMs() {
        return retryAfterMs;
    }
}

