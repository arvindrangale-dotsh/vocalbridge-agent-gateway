package com.vocalbridge.web;

import com.vocalbridge.domain.Agent;
import com.vocalbridge.domain.Tenant;
import com.vocalbridge.repo.AgentRepository;
import com.vocalbridge.repo.TenantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
public class AgentController {
    private final AgentRepository a;
    private final TenantRepository t;

    public AgentController(AgentRepository a, TenantRepository t) {
        this.a = a;
        this.t = t;
    }

    @PostMapping
    public Agent create(@RequestHeader("X-API-Key") String k, @RequestBody Agent ag) {
        Tenant tn = t.findAll().stream().filter(x -> x.getApiKey().equals(k)).findFirst().orElseThrow();
        ag.setTenant(tn);
        return a.save(ag);
    }

    @GetMapping
    public List<Agent> list(@RequestHeader("X-API-Key") String k) {
        Tenant tn = t.findAll().stream().filter(x -> x.getApiKey().equals(k)).findFirst().orElseThrow();
        return a.findAll().stream().filter(x -> x.getTenant().getId().equals(tn.getId())).toList();
    }
}
