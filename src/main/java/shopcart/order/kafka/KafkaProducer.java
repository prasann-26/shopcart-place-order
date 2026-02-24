package shopcart.order.kafka;

import org.springframework.kafka.core.KafkaTemplate;

public class KafkaProducer {
	
	private final KafkaTemplate<String, String> kafkaTemplate;
	
	public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public void produceMessage(String topic, String message) {
		kafkaTemplate.send(topic, message);
	}
}