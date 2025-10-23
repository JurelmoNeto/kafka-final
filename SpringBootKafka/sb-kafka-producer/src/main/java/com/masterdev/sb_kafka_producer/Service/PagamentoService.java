package com.masterdev.sb_kafka_producer.Service;

import com.masterdev.sb_kafka_producer.DTO.PagamentoDTO;
import com.masterdev.sb_kafka_producer.Producer.PagamentoProducer;
import org.springframework.stereotype.Service;

@Service
public class PagamentoService {

    private final PagamentoProducer producer;

    public PagamentoService(PagamentoProducer pagamentoProducer) {
        this.producer = pagamentoProducer;
    }

    public String processarPagamento(PagamentoDTO pagamentoDTO) {
        try {
            return producer.enviar(pagamentoDTO);
        } catch (Exception e) {
            //throw new RuntimeException(e);
            return " >>>> Erro ao enviar pagamento: " + e.getMessage();
        }

    }
}
