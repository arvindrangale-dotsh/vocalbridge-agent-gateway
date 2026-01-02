package com.vocalbridge.DTO;

public record TTSResult(
        byte[] audio,
        long latencyMs
) {}

