package com.masterdev.sb_kafka_producer.Controller;


import com.masterdev.sb_kafka_producer.DTO.PagamentoDTO;
import com.masterdev.sb_kafka_producer.Service.PagamentoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {

    private final PagamentoService service;

    public PagamentoController(PagamentoService service){
        this.service = service;
    }

    @PostMapping
    public String enviar(@RequestBody PagamentoDTO pagamentoDTO){
        return service.processarPagamento(pagamentoDTO);
    }
}
