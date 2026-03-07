package com.benedito.messaging.controller;

import com.benedito.messaging.kafka.HelloProducer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que expõe os endpoints (chamadas) da API da aplicação.
 * Classe que entermedia a comunicação entre as requisições do cliente HTTP
 * e a lógica interna da mensageria Kafka.
 */
@RestController
@RequestMapping("kafka")
public class HelloController {

    /**
     * Serviço responsável por realizar o envio de mensagens para o
     * cluster do Kafka.
     */
    private HelloProducer serviceKafka;

    /**
     * Construtor que inicia o {@link RestController} e faz a injeção
     * de dependência do serviço Kafka {@link HelloProducer}.
     *
     * @param serviceKafka instância de {@link HelloProducer}.
     */
    public HelloController(HelloProducer serviceKafka) {
        this.serviceKafka = serviceKafka;
    }

    /**
     * Chamada que recebe uma requisição HTTP na rota /kafka/hello/{name}
     * e a encaminha para o cluster do Kafka.
     *
     * @param name nome a ser processado, recebido diretamente na URL.
     *
     * @return uma {@link String} apenas para indicar o sucesso da operação.
     */
    @GetMapping("hello/{name}")
    public String hello(@PathVariable("name") String name){
        serviceKafka.sendMessage(name);
        return "OK";
    }
}