package com.vocalbridge.service;

import com.vocalbridge.DTO.STTResult;
import org.springframework.stereotype.Service;

@Service
public class MockSTTService {

    public STTResult transcribe(byte[] audioBytes) {
        long start = System.currentTimeMillis();

        // Mock behavior
        String text = "Hello, I want help with my invoice";

        long latency = System.currentTimeMillis() - start;

        return new STTResult(text, latency, audioBytes.length);
    }
}

