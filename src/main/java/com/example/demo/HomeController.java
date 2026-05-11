package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@Autowired
	private KafkaProducer kafkaProducer;
	
	@GetMapping("/sendMessage/{msg}")
	public void publishData(@PathVariable("msg") String msg) {
		System.out.println("Hello");
		kafkaProducer.publishMessage(msg);
	}
}
