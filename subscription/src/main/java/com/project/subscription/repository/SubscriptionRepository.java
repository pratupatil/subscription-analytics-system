package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.subscription.model.Subscription;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {

    List<Subscription> findByProviderIgnoreCase(String provider);
}