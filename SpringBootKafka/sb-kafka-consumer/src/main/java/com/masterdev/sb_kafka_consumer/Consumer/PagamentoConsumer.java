package com.masterdev.sb_kafka_consumer.Consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;


@Service
public class PagamentoConsumer {


    private final SimpMessagingTemplate messagingTemplate;


    public PagamentoConsumer(SimpMessagingTemplate messagingTemplate){
        this.messagingTemplate = messagingTemplate;
    }

    //@KafkaListener(topics = "${kafka.topic.pagamento}", groupId = "grupo-pagamentos")
    //public void consumer(String messagem){
        //System.out.println("### Mensagem recebida do Kafka : " + messagem);
   // }
    @KafkaListener(topics = "${kafka.topic.pagamento}", groupId = "grupo-pagamentos")
    public void consumer(String messagem){
        System.out.println("### Mensagem recebida do Kafka : " + messagem+ " ###") ;
        messagingTemplate.convertAndSend("/topic/messages", messagem);
    }




}
