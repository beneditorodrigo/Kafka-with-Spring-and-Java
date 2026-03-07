package com.benedito.messaging.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por produzir mensagens e enviá-las ao cluster Kafka.
 * Essa classe encapsula a lógica de publicação de eventos, facilitando o
 * uso de {@link KafkaTemplate} para o envio de mensagens para tópicos
 * específicos.
 */
@Service
public class HelloProducer {

    /**
     * Template do Kafka que será usado para abstrair as operações
     * de envio de mensagens para os tópicos.
     */
    private KafkaTemplate<String, String> kafkaTemplate;

    /**
     * Construtor da classe, responsável pela injeção de dependência
     * do {@link KafkaTemplate}.
     *
     * @param kafkaTemplate instância de Kafka Template.
     */
    public HelloProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Envia mensagem ao tópico específico "hello-topic".
     *
     * @param message a mensagem enviada ao cluster do Kafka.
     */
    public void sendMessage(String message){
        kafkaTemplate.send("hello-topic", message);
    }
}