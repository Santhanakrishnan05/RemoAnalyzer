package org.example.remoanalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EndpointMetrics {

    private String endpoint;
    private String method;
    private long requestCount;
    private double avgLatency;
    private double errorRate;

}

