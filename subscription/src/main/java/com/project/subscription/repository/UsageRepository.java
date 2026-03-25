package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.subscription.model.UsageRecord;

import java.util.List;

public interface UsageRepository extends JpaRepository<UsageRecord, Long> {

    List<UsageRecord> findBySubscriptionId(String subscriptionId);
}