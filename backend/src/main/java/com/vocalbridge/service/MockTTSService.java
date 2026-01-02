package com.vocalbridge.service;

import com.vocalbridge.DTO.TTSResult;
import org.springframework.stereotype.Service;

@Service
public class MockTTSService {

    public TTSResult synthesize(String text) {
        long start = System.currentTimeMillis();

        byte[] audio = text.getBytes(); // mock audio

        long latency = System.currentTimeMillis() - start;

        return new TTSResult(audio, latency);
    }
}

