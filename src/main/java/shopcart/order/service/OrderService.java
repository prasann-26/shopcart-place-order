package shopcart.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import shopcart.order.entity.OrderEntity;
import shopcart.order.repo.OrderRepository;

@Service
public class OrderService {
	
	@Autowired
	OrderRepository repo;
	
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	public String sendMessage(String key) {
		
		for(int i=0; i<3; i++) {
			OrderEntity entity = new OrderEntity();
			
			entity.setOrderStatus("SUCCESS");
			
			repo.save(entity);
			
			// topic, partition, key, data
			kafkaTemplate.send("order-data-hw", 0, key, "SUCCESS");
		}
		
		for(int i=0; i<3; i++) {
			OrderEntity entity = new OrderEntity();
			
			entity.setOrderStatus("FAILED");
			
			repo.save(entity);
			
			// topic, partition, key, data
			kafkaTemplate.send("order-data-hw", 1, key, "FAILED");
		}
		
		for(int i=0; i<3; i++) {
			OrderEntity entity = new OrderEntity();
			
			entity.setOrderStatus("PENDING");
			
			repo.save(entity);
			
			// topic, partition, key, data
			kafkaTemplate.send("order-data-hw", 2, key, "PENDING");
		}
	
		return " Message has been sent to Kafka";
		
	}
	
}