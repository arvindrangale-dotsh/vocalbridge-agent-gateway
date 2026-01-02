package com.vocalbridge.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
@Table(name = "idempotency_key")
public class IdempotencyKey {

    @Id
    @Column(name = "idem_key", length = 100)
    private String idemKey;

    @Lob
    @Column(name = "response_json")
    private String responseJson;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    public String getIdemKey() {
        return idemKey;
    }

    public void setIdemKey(String idemKey) {
        this.idemKey = idemKey;
    }

    public String getResponseJson() {
        return responseJson;
    }

    public void setResponseJson(String responseJson) {
        this.responseJson = responseJson;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}



