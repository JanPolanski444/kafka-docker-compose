package edu.kafka_docker_compose;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaDockerComposeApplication implements CommandLineRunner {

	private final MessageProducer producer;

	public KafkaDockerComposeApplication(MessageProducer producer) {
		this.producer = producer;
	}

	public static void main(String[] args) {
		SpringApplication.run(KafkaDockerComposeApplication.class, args);
	}

	@Override
	public void run(String... args) {
		producer.send("Hello Kafka (from Spring Boot)");
	}
}
