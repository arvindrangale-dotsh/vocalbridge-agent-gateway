package com.vocalbridge;

import com.vocalbridge.domain.Agent;
import com.vocalbridge.domain.Tenant;
import com.vocalbridge.repo.AgentRepository;
import com.vocalbridge.repo.TenantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedRunner implements CommandLineRunner {
    private final TenantRepository t;
    private final AgentRepository a;

    public SeedRunner(TenantRepository t, AgentRepository a) {
        this.t = t;
        this.a = a;
    }

    public void run(String... args) {
        if (t.count() == 0) {
            Tenant t1 = new Tenant();
            t1.setName("Acme");
            t1.setApiKey("key-acme");
            t.save(t1);
            Tenant t2 = new Tenant();
            t2.setName("Beta");
            t2.setApiKey("key-beta");
            t.save(t2);
            Agent ag = new Agent();
            ag.setName("SupportBot");
            ag.setPrimaryProvider("vendorA");
            ag.setFallbackProvider("vendorB");
            ag.setTenant(t1);
            a.save(ag);
        }
    }
}
