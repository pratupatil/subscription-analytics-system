package com.project.subscription.strategy;

public interface PricingStrategy {
    double calculateCost(double usage, double rate);
}