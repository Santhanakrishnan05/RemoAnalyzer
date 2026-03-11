package org.example.remoanalyzer.queue;

import org.example.remoanalyzer.model.RequestEvent;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class EventQueueManager {

    private final BlockingQueue<RequestEvent> queue =
            new LinkedBlockingQueue<>(10_000);

    public void offer(RequestEvent event) {
        queue.offer(event);
    }

    public List<RequestEvent> drainAll() {
        List<RequestEvent> events = new ArrayList<>();
        queue.drainTo(events);
        return events;
    }

    public int size() {
        return queue.size();
    }

}

