package shopcart.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
@EnableDiscoveryClient
public class ShopcartPlaceOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopcartPlaceOrderApplication.class, args);
	}
}