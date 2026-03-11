package org.example.remoanalyzer.service;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.model.RequestEvent;
import org.example.remoanalyzer.producer.EventProducerService;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProxyService {

    private final RestClient restClient;
    private final EventProducerService eventProducer;

    public ResponseEntity<String> forward(HttpServletRequest request, String body) {

        String path = request.getRequestURI().substring("/proxy".length());
        String query = request.getQueryString();
        String uri = query != null ? path + "?" + query : path;

        HttpMethod method = HttpMethod.valueOf(request.getMethod());

        long start = System.currentTimeMillis();

        try {

            ResponseEntity<String> response;

            if (body != null && !body.isBlank()) {

                String contentType = request.getContentType();
                MediaType mediaType = (contentType != null)
                        ? MediaType.parseMediaType(contentType)
                        : MediaType.APPLICATION_JSON;

                response = restClient.method(method)
                        .uri(uri)
                        .contentType(mediaType)
                        .body(body)
                        .retrieve()
                        .toEntity(String.class);
            } else {
                response = restClient.method(method)
                        .uri(uri)
                        .retrieve()
                        .toEntity(String.class);
            }

            long latency = System.currentTimeMillis() - start;
            publishEvent(path, method.name(), response.getStatusCode().value(), latency);

            return ResponseEntity
                    .status(response.getStatusCode())
                    .body(response.getBody());

        } catch (RestClientResponseException ex) {

            long latency = System.currentTimeMillis() - start;
            publishEvent(path, method.name(), ex.getStatusCode().value(), latency);

            return ResponseEntity
                    .status(ex.getStatusCode())
                    .body(ex.getResponseBodyAsString());

        } catch (Exception ex) {

            long latency = System.currentTimeMillis() - start;
            publishEvent(path, method.name(), 502, latency);

            return ResponseEntity
                    .status(502)
                    .body("Target service unavailable");
        }
    }

    private void publishEvent(String endpoint, String method, int status, long latency) {
        RequestEvent event = new RequestEvent();
        event.setEndpoint(endpoint);
        event.setMethod(method);
        event.setStatus(status);
        event.setLatency(latency);
        event.setTimestamp(LocalDateTime.now());
        eventProducer.publish(event);
    }

}
