
package com.eecuty.marketplace.model;

import java.time.Instant;
import java.util.UUID;

public abstract class AbstractEntity {
    private final String id;
    private final Instant createdAt;

    protected AbstractEntity() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
