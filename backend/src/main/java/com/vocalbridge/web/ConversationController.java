package com.vocalbridge.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vocalbridge.domain.Agent;
import com.vocalbridge.domain.ConversationSession;
import com.vocalbridge.domain.Message;
import com.vocalbridge.domain.UsageEvent;
import com.vocalbridge.provider.ProviderResult;
import com.vocalbridge.repo.*;
import com.vocalbridge.service.BillingService;
import com.vocalbridge.service.ChatService;
import com.vocalbridge.domain.IdempotencyKey;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    private final ConversationSessionRepository s;
    private final MessageRepository m;
    private final UsageEventRepository u;
    private final AgentRepository a;
    private final ChatService chat;
    private final BillingService bill;
    private final IdempotencyKeyRepository idempRepo;

    public ConversationController(ConversationSessionRepository s, MessageRepository m, UsageEventRepository u, AgentRepository a, ChatService c, BillingService b, IdempotencyKeyRepository idempRepo) {
        this.s = s;
        this.m = m;
        this.u = u;
        this.a = a;
        this.chat = c;
        this.bill = b;
        this.idempRepo = idempRepo;
    }

    @PostMapping("/start")
    public ConversationSession start(@RequestParam Long agentId, @RequestParam String customerId) {
        ConversationSession cs = new ConversationSession();
        cs.setId(UUID.randomUUID().toString());
        cs.setAgentId(agentId);
        cs.setCustomerId(customerId);
        return s.save(cs);
    }

//    @PostMapping("/{id}/message")
//    public Map<String, Object> msg(
//            @PathVariable String id,
//            @RequestBody String text
//    ) {
//        ConversationSession cs = s.findById(id).orElseThrow();
//        Agent ag = a.findById(cs.getAgentId()).orElseThrow();
//
//        try {
//            ProviderResult r = chat.chat(
//                    ag.getPrimaryProvider(),
//                    ag.getFallbackProvider(),
//                    text
//            );
//
//            // ---- Save user message ----
//            Message userMsg = new Message();
//            userMsg.setSessionId(id);
//            userMsg.setRole("user");
//            userMsg.setContent(text);
//            m.save(userMsg);
//
//            // ---- Save assistant message ----
//            Message assistantMsg = new Message();
//            assistantMsg.setSessionId(id);
//            assistantMsg.setRole("assistant");
//            assistantMsg.setContent(r.getText());
//            m.save(assistantMsg);
//
//            // ---- Billing ----
//            double cost = bill.cost(
//                    ag.getPrimaryProvider(),
//                    r.getTokensIn(),
//                    r.getTokensOut()
//            );
//
//            // ---- Usage event ----
//            UsageEvent usage = new UsageEvent();
//            usage.setTenantId(ag.getTenant().getId());
//            usage.setAgentId(ag.getId());
//            usage.setSessionId(id);
//            usage.setProvider(ag.getPrimaryProvider());
//            usage.setTokensIn(r.getTokensIn());
//            usage.setTokensOut(r.getTokensOut());
//            usage.setCost(cost);
//            u.save(usage);
//
//            return Map.of(
//                    "reply", r.getText(),
//                    "tokensIn", r.getTokensIn(),
//                    "tokensOut", r.getTokensOut(),
//                    "latencyMs", r.getLatencyMs(),
//                    "cost", cost
//            );
//
//        } catch (Exception e) {
//            return Map.of("error", "provider_failed");
//        }
//    }

    @PostMapping("/{id}/message")
    public Map<String, Object> msg(
            @PathVariable String id,
            @RequestBody String text,
            @RequestHeader(value = "Idempotency-Key", required = false) String idemKey
    ) {
        // 1. If idempotency key present, check cache
        if (idemKey != null) {
            Optional<IdempotencyKey> existing = idempRepo.findById(idemKey);
            if (existing.isPresent()) {
                return deserialize(existing.get().getResponseJson());
            }
        }

        ConversationSession cs = s.findById(id).orElseThrow();
        Agent ag = a.findById(cs.getAgentId()).orElseThrow();

        Map<String, Object> response;

        try {
            ProviderResult r =
                    chat.chat(ag.getPrimaryProvider(), ag.getFallbackProvider(), text);

            // Persist messages
            Message userMsg = new Message();
            userMsg.setSessionId(id);
            userMsg.setRole("user");
            userMsg.setContent(text);
            m.save(userMsg);

            Message botMsg = new Message();
            botMsg.setSessionId(id);
            botMsg.setRole("assistant");
            botMsg.setContent(r.getText());
            m.save(botMsg);

            // Billing
            double cost = bill.cost(
                    ag.getPrimaryProvider(),
                    r.getTokensIn(),
                    r.getTokensOut()
            );

            UsageEvent ue = new UsageEvent();
            ue.setTenantId(ag.getTenant().getId());
            ue.setAgentId(ag.getId());
            ue.setSessionId(id);
            ue.setProvider(ag.getPrimaryProvider());
            ue.setTokensIn(r.getTokensIn());
            ue.setTokensOut(r.getTokensOut());
            ue.setCost(cost);
            u.save(ue);

            response = Map.of(
                    "reply", r.getText(),
                    "tokensIn", r.getTokensIn(),
                    "tokensOut", r.getTokensOut(),
                    "latencyMs", r.getLatencyMs(),
                    "cost", cost
            );

        } catch (Exception e) {
            response = Map.of("error", "provider_failed");
        }

        // 2. Persist idempotency response
        if (idemKey != null) {
            IdempotencyKey record = new IdempotencyKey();
            record.setIdemKey(idemKey);
            record.setResponseJson(serialize(response));
            idempRepo.save(record);
        }

        return response;
    }

    private String serialize(Map<String, Object> map) {
        try {
            return new ObjectMapper().writeValueAsString(map);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Map<String, Object> deserialize(String json) {
        try {
            return new ObjectMapper().readValue(json, Map.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
