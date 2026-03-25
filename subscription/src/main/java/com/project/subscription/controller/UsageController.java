package com.project.subscription.controller;

import com.project.subscription.service.UsageService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.project.subscription.model.UsageRecord;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UsageController {

    @Autowired
    private UsageService service;

    @GetMapping("/usage")
    public List<UsageRecord> getUsage(
            @RequestParam(required = false) String provider,
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {
        return service.getFilteredUsage(provider, team, startDate, endDate);
    }

    @GetMapping("/total-cost")
public double totalCost(@RequestParam(required = false) String provider) {
    return service.getTotalCostByProvider(provider);
}

@GetMapping("/total-usage")
public double totalUsage(@RequestParam(required = false) String provider) {
    return service.getTotalUsageByProvider(provider);
}

    @GetMapping("/subscriptions")
    public int totalSubscriptions() {
        return service.getTotalSubscriptions();
    }

    @GetMapping("/average")
public double average(@RequestParam(required = false) String provider) {
    return service.getAverageByProvider(provider);
}

    @GetMapping("/cost-by-provider")
    public Map<String, Double> costByProvider() {
        return service.getCostByProvider();
    }
}