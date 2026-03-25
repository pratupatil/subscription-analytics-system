package com.project.subscription.factory;

import com.project.subscription.strategy.PricingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PricingFactory {

    @Autowired
    private List<PricingStrategy> strategies;

    public PricingStrategy getStrategy(String provider) {
        return strategies.stream()
                .filter(s -> s.getClass().getSimpleName().toLowerCase().contains(provider.toLowerCase()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Strategy not found"));
    }
}