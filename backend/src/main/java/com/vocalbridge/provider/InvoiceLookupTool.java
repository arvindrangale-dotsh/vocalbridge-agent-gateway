package com.vocalbridge.provider;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class InvoiceLookupTool implements Tool {

    @Override
    public String name() {
        return "InvoiceLookup";
    }

    @Override
    public Map<String, Object> execute(Map<String, Object> input) {
        return Map.of(
                "invoiceId", input.get("invoiceId"),
                "status", "PAID",
                "amount", 1299,
                "currency", "INR"
        );
    }
}

