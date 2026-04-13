package producer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import producer.dto.ProdutoDto;
import producer.service.ProducerWorkerService;

@RestController
@RequestMapping("/kafka")
public class ProdutoController {

    private final ProducerWorkerService producerWorker;

    public ProdutoController(ProducerWorkerService producerWorker) {
        this.producerWorker = producerWorker;
    }

    @PostMapping
    public ResponseEntity<String> send(@RequestBody ProdutoDto produtoDto) {
        producerWorker.producer(produtoDto);
        return ResponseEntity.accepted().body(String.format("Produto enviado '%s' com sucesso na rota '%s'", produtoDto.content(), produtoDto.route()));
    }

}
