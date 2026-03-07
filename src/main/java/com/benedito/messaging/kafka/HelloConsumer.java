package com.benedito.messaging.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por escutar e processar mensagens recebidas
 * do cluster Kafka.
 */
@Service
public class HelloConsumer {

    /**
     * Método que escuta e processa as mensagens recebidas pelo
     * tópico "hello-topic".
     *
     * @param message conteúdo da mensagem recebida pelo Kafka.
     * A anotação {@link KafkaListener} especifica que o método deve
     * escutar especificamente o tópico "hello-topic" dentro do "group-1".
     * Toda vez que o tópico receber uma nova mensagem do cluster, esse
     * método será executado.
     */
    @KafkaListener(topics = "hello-topic", groupId = "group-1")
    public void receiveMessage(String message){
        System.out.println("Consumer Message: " + message);
    }
}
