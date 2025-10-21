# RSocket Client Demo

Este proyecto es un cliente RSocket que demuestra la comunicación reactiva con un servidor RSocket mediante TCP.

## Descripción

Este cliente RSocket está construido con Spring Boot y utiliza el protocolo RSocket para establecer comunicación reactiva con un servidor. El proyecto implementa un patrón de comunicación request-response simple.

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior
- Un servidor RSocket ejecutándose en localhost:7000

## Tecnologías

- Spring Boot 3.4.10
- RSocket
- Project Reactor

## Estructura del Proyecto

```
rsocket-client/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/enterprise/app/rsocket_client/
│   │   │       └── RsocketClientApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Cómo Ejecutar

1. Asegúrate de tener un servidor RSocket ejecutándose en localhost:7000
2. Ejecuta la aplicación:

```bash
./mvnw spring-boot:run
```

## Funcionamiento

El cliente:
1. Se conecta a un servidor RSocket en localhost:7000 mediante TCP
2. Envía un mensaje "Arnold" utilizando el patrón request-response
3. Recibe y muestra la respuesta del servidor
4. Cierra la conexión

## Configuración

La configuración principal se encuentra en `application.properties`:

```properties
spring.application.name=rsocket-client
```