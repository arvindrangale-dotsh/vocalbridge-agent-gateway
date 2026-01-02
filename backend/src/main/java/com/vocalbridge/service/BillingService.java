package com.vocalbridge.service;

import org.springframework.stereotype.Service;

@Service
public class BillingService {
    public double cost(String provider, int in, int out) {
        double rate = provider.equals("vendorA") ? 0.002 : 0.003;
        return ((in + out) / 1000.0) * rate;
    }
}
