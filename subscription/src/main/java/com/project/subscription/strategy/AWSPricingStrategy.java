package com.project.subscription.strategy;

import org.springframework.stereotype.Component;

@Component
public class AWSPricingStrategy implements PricingStrategy {

    @Override
    public double calculateCost(double usage, double rate) {
        return usage * rate;
    }
}