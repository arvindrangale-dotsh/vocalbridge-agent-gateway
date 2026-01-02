package com.vocalbridge;

import com.vocalbridge.service.BillingService;
import org.junit.jupiter.api.Test;

public class BillingTest {
    @Test
    void cost() {
        BillingService b = new BillingService();
        assert (b.cost("vendorA", 500, 500) > 0);
    }
}
