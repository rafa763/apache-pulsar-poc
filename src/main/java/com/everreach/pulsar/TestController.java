package com.everreach.pulsar;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Controller
@RestController()
@RequiredArgsConstructor
@RequestMapping("/test")
public class TestController {

    private final Producer producer;

    @GetMapping
    public String test() {
        log.info("Test endpoint called");
        producer.sendMessage("test", "Helloxx World!");
        producer.sendMessage("test", "Helloxx2 World!");
        producer.sendMessage("test", "Helloxx3 World!");
        producer.sendMessage("test", "Helloxx4 World!");
        producer.sendMessage("test", "Helloxx5 World!");
        log.info("Messages sent to Pulsar");
        return "test";
    }
}
