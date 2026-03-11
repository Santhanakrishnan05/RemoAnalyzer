package org.example.remoanalyzer.scheduler;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.service.MetricsAggregatorService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MetricsAggregationScheduler {

    private final MetricsAggregatorService aggregatorService;

    @Scheduled(fixedRate = 5000)
    public void aggregate() {
        aggregatorService.aggregate();
    }

}

