package com.vocalbridge;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.vocalbridge.service.BillingService;
import org.junit.jupiter.api.Test;

class BillingServiceTest {

    @Test
    void calculatesCostForVendorA() {
        BillingService billingService = new BillingService();

        double cost = billingService.cost("vendorA", 1000, 500);

        assertTrue(cost > 0);
    }

    @Test
    void calculatesCostForVendorB() {
        BillingService billingService = new BillingService();

        double cost = billingService.cost("vendorB", 800, 400);

        assertTrue(cost > 0);
    }
}

