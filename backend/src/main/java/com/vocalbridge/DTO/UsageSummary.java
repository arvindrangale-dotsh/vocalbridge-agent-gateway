package com.vocalbridge.DTO;

import java.util.Map;

public class UsageSummary {

    private Long tenantId;
    private long events;
    private long tokens;
    private double cost;
    private Map<String, Double> byProvider;

    public UsageSummary(
            Long tenantId,
            long events,
            long tokens,
            double cost,
            Map<String, Double> byProvider
    ) {
        this.tenantId = tenantId;
        this.events = events;
        this.tokens = tokens;
        this.cost = cost;
        this.byProvider = byProvider;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public long getEvents() {
        return events;
    }

    public long getTokens() {
        return tokens;
    }

    public double getCost() {
        return cost;
    }

    public Map<String, Double> getByProvider() {
        return byProvider;
    }
}

