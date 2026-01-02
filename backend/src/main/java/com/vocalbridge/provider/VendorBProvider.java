package com.vocalbridge.provider;

import com.vocalbridge.Exception.RateLimitException;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class VendorBProvider implements AIProvider {
    private final Random r = new Random();

//    public ProviderResult chat(String p) throws Exception {
//        int l = 150 + r.nextInt(300);
//        Thread.sleep(l);
//        if (r.nextInt(7) == 0) throw new RuntimeException("429");
//        return new ProviderResult("VendorB replies", 100, 150, l);
//    }

//    public ProviderResult chat(String prompt) throws Exception {
//        int latency = 150 + r.nextInt(300);
//        Thread.sleep(latency);
//
//        // ~14% rate limit
//        if (r.nextInt(7) == 0) {
//            throw new RuntimeException("429");
//        }
//
//        int tokensIn = estimateTokens(prompt);
//
//        String reply = "VendorB replies thoughtfully to: " + prompt;
//        int tokensOut = estimateTokens(reply);
//
//        return new ProviderResult(
//                reply,
//                tokensIn,
//                tokensOut,
//                latency
//        );
//    }

    public ProviderResult chat(String prompt) throws Exception {

        int latency = 150 + r.nextInt(300);
        Thread.sleep(latency);

        // Simulate HTTP 429 with retry-after
        if (r.nextInt(7) == 0) {
            int retryAfterMs = 500 + r.nextInt(1000);
            throw new RateLimitException("VendorB rate limited", retryAfterMs);
        }

        // Simulate VendorB OpenAI-style response
        int tokensIn = estimateTokens(prompt);

        String content = "VendorB replies to: " + prompt;
        int tokensOut = estimateTokens(content);

        // Normalize to ProviderResult
        return new ProviderResult(
                content,
                tokensIn,
                tokensOut,
                latency
        );
    }


    private int estimateTokens(String text) {
        return Math.max(1, text.length() / 4);
    }

    public String name() {
        return "vendorB";
    }
}
