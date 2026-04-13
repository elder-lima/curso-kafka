package producer.service;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import producer.dto.ProdutoDto;

@Service
public class ProducerWorkerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProducerWorkerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void producer(ProdutoDto produtoDto) {

        ProducerRecord<String, String> record = new ProducerRecord<>(produtoDto.route(), produtoDto.content());
        try {
            var result = kafkaTemplate.send(record);
            System.out.println("Mensagem Enviada com sucesso!");
            System.out.println("Tópico: "+ result.get().getRecordMetadata().topic());
            System.out.println("Partition: "+ result.get().getRecordMetadata().partition());
            System.out.println("Offset: " + result.get().getRecordMetadata().offset());

        } catch (Exception e) {
            System.out.println("Erro ao enviar mensagem para o Kafka!");
            e.printStackTrace();
        }

    }

}
