package com.vocalbridge;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.vocalbridge.provider.AIProvider;
import com.vocalbridge.provider.ProviderResult;
import com.vocalbridge.provider.VendorAProvider;
import com.vocalbridge.provider.VendorBProvider;
import org.junit.jupiter.api.Test;

class ProviderAdapterTest {

    @Test
    void vendorAResponds() throws Exception {
        AIProvider provider = new VendorAProvider();
        ProviderResult result = provider.chat("hello");

        assertNotNull(result.getText());
    }

    @Test
    void vendorBResponds() throws Exception {
        AIProvider provider = new VendorBProvider();
        ProviderResult result = provider.chat("hello");

        assertNotNull(result.getText());
    }
}


