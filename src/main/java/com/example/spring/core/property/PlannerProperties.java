package com.example.spring.core.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PlannerProperties {

    private Integer defaultDuration;
    private Integer batchSize;

    public PlannerProperties(
            @Value("${planner.default-duration}") Integer defaultDuration,
            @Value("${planner.batch-size}") Integer batchSize) {
        this.defaultDuration = defaultDuration;
        this.batchSize = batchSize;
    }

    public Integer getDefaultDuration() {
        return defaultDuration;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    @Override
    public String toString() {
        return "PlannerProperties{" +
                "defaultDuration=" + defaultDuration +
                ", batchSize=" + batchSize +
                '}';
    }
}
