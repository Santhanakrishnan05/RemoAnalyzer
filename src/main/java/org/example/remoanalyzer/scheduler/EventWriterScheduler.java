package org.example.remoanalyzer.scheduler;

import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.consumer.EventWriterService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventWriterScheduler {

    private final EventWriterService writerService;

    @Scheduled(fixedRate = 2000)
    public void write() {
        writerService.flush();
    }

}

