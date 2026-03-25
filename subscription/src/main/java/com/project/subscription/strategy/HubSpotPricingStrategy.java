package com.project.subscription.strategy;

import org.springframework.stereotype.Component;

@Component
public class HubSpotPricingStrategy implements PricingStrategy {

    @Override
    public double calculateCost(double usage, double rate) {
        return usage * rate;
    }
}