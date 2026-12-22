package com.flashalpha.historical;

import com.google.gson.JsonObject;

/**
 * HTTP 429. Historical requests do not count toward the daily quota; a 429 means more than 4
 * historical requests were in flight for the account ({@code concurrency_limit}). Retry when
 * one completes.
 */
public class RateLimitException extends FlashAlphaHistoricalException {
    private final Integer retryAfter;

    public RateLimitException(String message, JsonObject response, Integer retryAfter) {
        super(message, 429, response);
        this.retryAfter = retryAfter;
    }

    public Integer getRetryAfter() { return retryAfter; }
}
