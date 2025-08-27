package com.everreach.pulsar;

import lombok.extern.slf4j.Slf4j;
import org.springframework.pulsar.annotation.PulsarListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class Consumer {

    @PulsarListener(subscriptionName = "my-subscription", topics = "test", batch = true)
    public void consume(List<String> messages) {
        log.info("📦 Received batch of {} messages", messages.size());
        messages.forEach(msg -> log.info("✉️ {}", msg));
    }
}
