package com.project.subscription.config;

import com.project.subscription.model.Subscription;
import com.project.subscription.model.UsageRecord;
import com.project.subscription.repository.SubscriptionRepository;
import com.project.subscription.repository.UsageRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader implements CommandLineRunner {

    @Autowired
    private SubscriptionRepository subRepo;

    @Autowired
    private UsageRepository usageRepo;

    @Override
    public void run(String... args) {

        // 🔥 SUBSCRIPTIONS
        Subscription s1 = new Subscription();
        s1.setId("sub1");
        s1.setProvider("AWS");
        s1.setProduct("EC2");
        s1.setRate(2.0);
        s1.setUnit("hours");

        Subscription s2 = new Subscription();
        s2.setId("sub2");
        s2.setProvider("AWS");
        s2.setProduct("S3");
        s2.setRate(1.5);
        s2.setUnit("GB");

        Subscription s3 = new Subscription();
        s3.setId("sub3");
        s3.setProvider("HubSpot");
        s3.setProduct("CRM");
        s3.setRate(3.0);
        s3.setUnit("users");

        List<Subscription> subList = new ArrayList<>();

subList.add(s1);
subList.add(s2);
subList.add(s3);

subRepo.saveAll(subList);

        UsageRecord u1 = new UsageRecord();
        u1.setSubscriptionId("sub1");
        u1.setUsage(50);
        u1.setDate("2026-03-01");

        UsageRecord u2 = new UsageRecord();
        u2.setSubscriptionId("sub2");
        u2.setUsage(100);
        u2.setDate("2026-03-01");

        UsageRecord u3 = new UsageRecord();
        u3.setSubscriptionId("sub3");
        u3.setUsage(20);
        u3.setDate("2026-03-01");

        List<UsageRecord> usageList = new ArrayList<>();

usageList.add(u1);
usageList.add(u2);
usageList.add(u3);

usageRepo.saveAll(usageList);
    }
}