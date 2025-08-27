package com.everreach.pulsar;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.pulsar.core.PulsarTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class Producer {

    private final PulsarTemplate<String> pulsarTemplate;

    public void sendMessage(String topic, String message) {
        pulsarTemplate.send(topic, message);
        log.info("✅ Sent message to topic {}: {}", topic, message);
    }
}
