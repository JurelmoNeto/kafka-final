package com.masterdev.sb_kafka_consumer.controller;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    // Acessar o painel no navegador: http://localhost:8082
    @MessageMapping("/hello")
    @SendTo("/topic/messages")
    public String sendMessage(String message){
        return message;
    }
}
