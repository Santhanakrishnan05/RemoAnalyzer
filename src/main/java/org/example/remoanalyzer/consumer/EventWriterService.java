package org.example.remoanalyzer.consumer;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.model.RequestEvent;
import org.example.remoanalyzer.queue.EventQueueManager;
import org.example.remoanalyzer.repository.RequestEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventWriterService {

    private final EventQueueManager queueManager;
    private final RequestEventRepository repository;

    public void flush() {
        List<RequestEvent> events = queueManager.drainAll();
        if (!events.isEmpty()) {
            repository.saveAll(events);
        }
    }

}

