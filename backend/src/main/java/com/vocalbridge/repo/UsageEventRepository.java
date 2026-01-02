package com.vocalbridge.repo;

import com.vocalbridge.domain.UsageEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface UsageEventRepository extends JpaRepository<UsageEvent, Long> {

    List<UsageEvent> findByTenantId(Long tenantId);

    List<UsageEvent> findByTenantIdAndTimestampBetween(
            Long tenantId,
            Instant from,
            Instant to
    );
}
