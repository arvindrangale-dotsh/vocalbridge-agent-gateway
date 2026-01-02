package com.vocalbridge.service;

import com.vocalbridge.Exception.RateLimitException;
import com.vocalbridge.provider.AIProvider;
import com.vocalbridge.provider.ProviderResult;
import com.vocalbridge.service.ToolRegistry;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {
//    private final Map<String, AIProvider> p = new HashMap<>();
//
//    public ChatService(List<AIProvider> list) {
//        list.forEach(x -> p.put(x.name(), x));
//    }
//
//    public ProviderResult chat(String pri, String fb, String msg) throws Exception {
//        try {
//            return p.get(pri).chat(msg);
//        } catch (Exception e) {
//            if (fb != null) return p.get(fb).chat(msg);
//            throw e;
//        }
//    }

    private final Map<String, AIProvider> providers = new HashMap<>();
    private final ToolRegistry toolRegistry;

//    public ChatService(List<AIProvider> list) {
//        list.forEach(p -> providers.put(p.name(), p));
//    }

    public ChatService(List<AIProvider> list, ToolRegistry toolRegistry) {
        list.forEach(p -> providers.put(p.name(), p));
        this.toolRegistry = toolRegistry;
    }

    public ProviderResult chat(String primary, String fallback, String message)throws Exception {

        // 🔧 TOOL INVOCATION (MINIMAL & SAFE)
        if (message.toLowerCase().contains("invoice")) {
            toolRegistry.get("InvoiceLookup")
                    .ifPresent(tool -> {
                        Map<String, Object> result =
                                tool.execute(Map.of("invoiceId", "INV-123"));
                        System.out.println("Tool executed: " + result);
                    });
        }

        try {
            // Try primary provider
            return providers.get(primary).chat(message);

        } catch (RateLimitException e) {

            // Respect retry-after from VendorB
            try {
                Thread.sleep(e.getRetryAfterMs());
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }

            // After rate limit, try fallback if available
            if (fallback != null) {
                return providers.get(fallback).chat(message);
            }

            throw e;

        } catch (RuntimeException e) {

            // Other transient failures (500, timeout)
            if (fallback != null) {
                return providers.get(fallback).chat(message);
            }

            throw e;
        }
    }
}
