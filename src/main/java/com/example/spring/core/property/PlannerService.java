package com.example.spring.core.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PlannerService {

    private boolean enabled;
    private final PlannerProperties plannerProperties;

    public PlannerService(
            @Value("${planner.enabled:false}") boolean enabled,
            PlannerProperties plannerProperties) {
        this.enabled = enabled;
        this.plannerProperties = plannerProperties;
    }

    public void printConfig() {
        System.out.println("enabled=" + enabled);
        System.out.println("defaultDuration=" + plannerProperties.getDefaultDuration());
        System.out.println("batchSize=" + plannerProperties.getBatchSize());
    }
}
