package org.example.remoanalyzer.controller;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.model.EndpointMetrics;
import org.example.remoanalyzer.service.MetricsAggregatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequiredArgsConstructor
public class MetricsController {

    private final MetricsAggregatorService aggregatorService;

    @GetMapping("/metrics")
    public Collection<EndpointMetrics> metrics() {
        return aggregatorService.getMetrics();
    }

}

