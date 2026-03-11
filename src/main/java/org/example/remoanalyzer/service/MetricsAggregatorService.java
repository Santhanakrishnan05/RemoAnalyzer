package org.example.remoanalyzer.service;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.model.EndpointMetrics;
import org.example.remoanalyzer.repository.RequestEventRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MetricsAggregatorService {

    private final RequestEventRepository repository;

    private volatile Map<String, EndpointMetrics> metricsCache = Collections.emptyMap();

    public void aggregate() {

        List<Object[]> rows = repository.aggregateMetrics();

        Map<String, EndpointMetrics> updated = new HashMap<>();

        for (Object[] row : rows) {
            String endpoint = (String) row[0];
            String method = (String) row[1];
            long count = (Long) row[2];
            double avgLatency = (Double) row[3];
            long errors = (Long) row[4];
            double errorRate = count > 0 ? (double) errors / count : 0.0;

            String key = method + " " + endpoint;
            updated.put(key, new EndpointMetrics(endpoint, method, count, avgLatency, errorRate));
        }

        metricsCache = Collections.unmodifiableMap(updated);
    }

    public Collection<EndpointMetrics> getMetrics() {
        return metricsCache.values();
    }

}

