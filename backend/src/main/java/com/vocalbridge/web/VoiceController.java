package com.vocalbridge.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.vocalbridge.service.MockSTTService;
import com.vocalbridge.service.ChatService;
import com.vocalbridge.service.MockTTSService;
import com.vocalbridge.DTO.STTResult;
import com.vocalbridge.DTO.TTSResult;
import com.vocalbridge.provider.ProviderResult;

@RestController
@RequestMapping("/api/voice")
public class VoiceController {

    private final ChatService chatService;
    private final MockSTTService stt;
    private final MockTTSService tts;

    public VoiceController(ChatService chatService,
                           MockSTTService stt,
                           MockTTSService tts) {
        this.chatService = chatService;
        this.stt = stt;
        this.tts = tts;
    }

    @PostMapping("/message")
    public ResponseEntity<byte[]> voiceMessage(
            @RequestHeader("X-API-Key") String apiKey,
            @RequestHeader(value = "Idempotency-Key", required = false) String idemKey,
            @RequestParam String primaryProvider,
            @RequestParam(required = false) String fallbackProvider,
            @RequestPart MultipartFile audio
    ) throws Exception {

        STTResult sttResult = stt.transcribe(audio.getBytes());

        ProviderResult chatResult =
                chatService.chat(primaryProvider, fallbackProvider, sttResult.text());

        TTSResult ttsResult = tts.synthesize(chatResult.getText());

        return ResponseEntity.ok()
                .header("X-STT-Latency", String.valueOf(sttResult.latencyMs()))
                .header("X-TTS-Latency", String.valueOf(ttsResult.latencyMs()))
                .body(ttsResult.audio());
    }
}
