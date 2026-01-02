package com.vocalbridge.provider;

import java.util.Map;

public interface Tool {
    String name();
    Map<String, Object> execute(Map<String, Object> input);
}

