package com.vocalbridge.DTO;

public record STTResult(
        String text,
        long latencyMs,
        long audioBytes
) {}

