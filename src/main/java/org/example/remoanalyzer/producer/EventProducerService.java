package org.example.remoanalyzer.producer;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.model.RequestEvent;
import org.example.remoanalyzer.queue.EventQueueManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventProducerService {

    private final EventQueueManager queueManager;

    public void publish(RequestEvent event) {
        queueManager.offer(event);
    }

}

