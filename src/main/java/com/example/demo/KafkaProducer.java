package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	private String TOPIC_NAME="my-topic";
	
	public void publishMessage(String message) {
		System.out.println("we are in producer");
		kafkaTemplate.send(TOPIC_NAME,message);
		System.out.println("message " + message +" has been successfully published to the topic");
	}
	
}
