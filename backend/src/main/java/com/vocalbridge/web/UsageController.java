package com.vocalbridge.web;

import com.vocalbridge.domain.Tenant;
import com.vocalbridge.DTO.UsageSummary;
import com.vocalbridge.repo.TenantRepository;
import com.vocalbridge.service.UsageService;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

@RestController
@RequestMapping("/api/usage")
public class UsageController {

    private final UsageService usageService;
    private final TenantRepository tenantRepo;

    public UsageController(
            UsageService usageService,
            TenantRepository tenantRepo
    ) {
        this.usageService = usageService;
        this.tenantRepo = tenantRepo;
    }

    @GetMapping
    public UsageSummary getUsage(
            @RequestHeader("X-API-Key") String apiKey,
            @RequestParam(required = false) LocalDate from,
            @RequestParam(required = false) LocalDate to
    ) {
        Tenant tenant = tenantRepo.findByApiKey(apiKey)
                .orElseThrow(() -> new RuntimeException("Invalid API key"));

        Instant fromTs = from != null
                ? from.atStartOfDay().toInstant(ZoneOffset.UTC)
                : null;

        Instant toTs = to != null
                ? to.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC)
                : null;

        return usageService.getTenantUsage(
                tenant.getId(),
                fromTs,
                toTs
        );
    }
}
