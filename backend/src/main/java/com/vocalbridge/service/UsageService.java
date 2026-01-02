package com.vocalbridge.service;

import com.vocalbridge.domain.UsageEvent;
import com.vocalbridge.DTO.UsageSummary;
import com.vocalbridge.repo.UsageEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UsageService {

    private final UsageEventRepository usageRepo;

    public UsageService(UsageEventRepository usageRepo) {
        this.usageRepo = usageRepo;
    }

    public UsageSummary getTenantUsage(
            Long tenantId,
            Instant from,
            Instant to
    ) {
        List<UsageEvent> events;

        if (from != null && to != null) {
            events = usageRepo.findByTenantIdAndTimestampBetween(
                    tenantId, from, to
            );
        } else {
            events = usageRepo.findByTenantId(tenantId);
        }

        long totalEvents = events.size();
        long totalTokens = 0;
        double totalCost = 0.0;

        Map<String, Double> byProvider = new HashMap<>();

        for (UsageEvent e : events) {
            totalTokens += e.getTokensIn() + e.getTokensOut();
            totalCost += e.getCost();

            byProvider.merge(
                    e.getProvider(),
                    e.getCost(),
                    Double::sum
            );
        }

        return new UsageSummary(
                tenantId,
                totalEvents,
                totalTokens,
                round(totalCost),
                byProvider
        );
    }

    private double round(double v) {
        return Math.round(v * 10000.0) / 10000.0;
    }
}

