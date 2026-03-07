## Integração do Spring Boot & Apache Kafka
Este projeto demonstra a integração básica entre uma aplicação Spring Boot e o Apache Kafka. O objetivo é ilustrar um fluxo simples de mensageria assíncrona, onde uma API REST recebe um parâmetro, um produtor envia essa informação para um tópico do Kafka e um consumidor processa essa mensagem em segundo plano.

## Arquitetura do Fluxo

    participant User as Usuário (HTTP)
    participant Controller as HelloController
    participant Producer as HelloProducer
    participant Topic as Tópico (hello-topic)
    participant Consumer as HelloConsumer

    User->>Controller: GET /kafka/hello/{name}
    Controller->>Producer: sendMessage(name)
    Producer->>Topic: publica mensagem
    Topic->>Consumer: consome mensagem
    Consumer->>Consumer: imprime no log

## Pré-requisitos
Para rodar este projeto localmente, você precisará de:
* Java 17 ou superior
* Maven
* Docker e Docker Compose (para subir o broker Kafka localmente)

# Como rodar o projeto
## 1. Iniciar o Kafka
A maneira mais fácil de rodar o Kafka para desenvolvimento é via Docker. Acesse a raiz do projeto, onde contém um arquivo docker-compose.yml com a imagem do Kafka e suba o serviço:
* docker-compose up -d
## 2. Rodar a aplicação
Use o comando Maven no terminal:
* mvn spring-boot:run
* Se preferir, utilize uma IDE para subir/rodar o projeto.

# Como testar
Após a aplicação iniciar, você pode disparar uma requisição através do seu navegador ou de um cliente como o Postman/Insomnia ou cURL:
* curl http://localhost:8080/kafka/hello/SeuNome

Ao executar o comando, verifique o console da sua IDE/Terminal. Você deverá ver a saída:
* Consumer Message: SeuNome
