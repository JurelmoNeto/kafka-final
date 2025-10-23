package com.masterdev.sb_kafka_producer.DTO;

import lombok.Data;

@Data
public class PagamentoDTO {

    private String id;

    private Double valor;

    private String metodo;

}
