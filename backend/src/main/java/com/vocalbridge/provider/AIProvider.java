package com.vocalbridge.provider;

import com.vocalbridge.Exception.RateLimitException;

public interface AIProvider {
    ProviderResult chat(String prompt) throws Exception;

    String name();
}
