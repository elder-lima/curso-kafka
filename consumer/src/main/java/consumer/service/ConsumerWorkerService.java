package consumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerWorkerService {

    @KafkaListener(
            topics = "rota-recebimento-produtos",
            groupId = "consumer-group-v1",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void receiveProducts(String message) {
        System.out.println("Received product message: " + message);
    }


}
