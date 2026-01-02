package com.vocalbridge.provider;

import com.vocalbridge.Exception.RateLimitException;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class VendorAProvider implements AIProvider {
    private final Random r = new Random();

//    public ProviderResult chat(String p) throws Exception {
//        int l = 100 + r.nextInt(400);
//        Thread.sleep(l);
//        if (r.nextInt(10) == 0) throw new RuntimeException("500");
//        return new ProviderResult("VendorA says hi", 120, 180, l);
//    }

    public ProviderResult chat(String prompt) throws Exception {
        int latency = 100 + r.nextInt(400);
        Thread.sleep(latency);

        // 10% failure
        if (r.nextInt(10) == 0) {
            throw new RuntimeException("500");
        }

        int tokensIn = estimateTokens(prompt);

        // Simulate variable output length
        String reply = "VendorA says: " + prompt;
        int tokensOut = estimateTokens(reply);

        return new ProviderResult(
                reply,
                tokensIn,
                tokensOut,
                latency
        );
    }


    public String name() {
        return "vendorA";
    }

    private int estimateTokens(String text) {
        return Math.max(1, text.length() / 4);
    }

}
