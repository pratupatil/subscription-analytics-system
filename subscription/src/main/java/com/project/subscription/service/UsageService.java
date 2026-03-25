package com.project.subscription.service;

import com.project.subscription.factory.PricingFactory;
import com.project.subscription.model.Subscription;
import com.project.subscription.model.UsageRecord;
import com.project.subscription.repository.SubscriptionRepository;
import com.project.subscription.repository.UsageRepository;
import com.project.subscription.strategy.PricingStrategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UsageService {

    @Autowired
    private UsageRepository usageRepo;

    @Autowired
    private SubscriptionRepository subRepo;

    @Autowired
    private PricingFactory factory;

    public List<UsageRecord> getFilteredUsage(String provider, String team,
                                              String startDate, String endDate) {

        List<UsageRecord> result = new ArrayList<>();

        for (UsageRecord u : usageRepo.findAll()) {

            String subId = u.getSubscriptionId();
            if (subId == null || subId.isEmpty()) continue;

            Subscription sub = subRepo.findById(subId).orElse(null);
            if (sub == null) continue;

            if (provider != null && !provider.isEmpty() &&
                    !sub.getProvider().equalsIgnoreCase(provider)) {
                continue;
            }

            if (startDate != null && endDate != null &&
                    !startDate.isEmpty() && !endDate.isEmpty()) {

                if (u.getDate().compareTo(startDate) < 0 ||
                        u.getDate().compareTo(endDate) > 0) {
                    continue;
                }
            }

            result.add(u);
        }

        return result;
    }

    public double getTotalCostByProvider(String provider) {

        double total = 0;

        for (UsageRecord u : usageRepo.findAll()) {

            String subId = u.getSubscriptionId();
            if (subId == null || subId.isEmpty()) continue;

            Subscription sub = subRepo.findById(subId).orElse(null);
            if (sub == null) continue;

            if (provider != null && !provider.isEmpty() &&
                    !sub.getProvider().equalsIgnoreCase(provider)) {
                continue;
            }

            try {
                PricingStrategy strategy = factory.getStrategy(sub.getProvider());

                total += strategy.calculateCost(
                        u.getUsage(),
                        sub.getRate()
                );

            } catch (Exception e) {
                continue;
            }
        }

        return total;
    }

    public double getTotalUsageByProvider(String provider) {

        double total = 0;

        for (UsageRecord u : usageRepo.findAll()) {

            String subId = u.getSubscriptionId();
            if (subId == null || subId.isEmpty()) continue;

            Subscription sub = subRepo.findById(subId).orElse(null);
            if (sub == null) continue;

            if (provider != null && !provider.isEmpty() &&
                    !sub.getProvider().equalsIgnoreCase(provider)) {
                continue;
            }

            total += u.getUsage();
        }

        return total;
    }

    public int getTotalSubscriptions() {
        return (int) subRepo.count();
    }

    public double getAverageByProvider(String provider) {

        double totalCost = 0;
        int count = 0;

        for (UsageRecord u : usageRepo.findAll()) {

            String subId = u.getSubscriptionId();
            if (subId == null || subId.isEmpty()) continue;

            Subscription sub = subRepo.findById(subId).orElse(null);
            if (sub == null) continue;

            if (provider != null && !provider.isEmpty() &&
                    !sub.getProvider().equalsIgnoreCase(provider)) {
                continue;
            }

            try {
                PricingStrategy strategy = factory.getStrategy(sub.getProvider());

                totalCost += strategy.calculateCost(
                        u.getUsage(),
                        sub.getRate()
                );

                count++;

            } catch (Exception e) {
                continue;
            }
        }

        return count == 0 ? 0 : totalCost / count;
    }

    public Map<String, Double> getCostByProvider() {

        Map<String, Double> result = new HashMap<>();

        for (UsageRecord u : usageRepo.findAll()) {

            String subId = u.getSubscriptionId();
            if (subId == null || subId.isEmpty()) continue;

            Subscription sub = subRepo.findById(subId).orElse(null);
            if (sub == null) continue;

            try {
                PricingStrategy strategy = factory.getStrategy(sub.getProvider());

                double cost = strategy.calculateCost(
                        u.getUsage(),
                        sub.getRate()
                );

                result.put(sub.getProvider(),
                        result.getOrDefault(sub.getProvider(), 0.0) + cost);

            } catch (Exception e) {
                continue;
            }
        }

        return result;
    }
}