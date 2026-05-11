package com.example.demo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

	@KafkaListener(topics = "my-topic", groupId = "my-group")
	public void consumeMessage(String msg) {
		System.out.println("The consumed messages are "+msg);
	}
}
