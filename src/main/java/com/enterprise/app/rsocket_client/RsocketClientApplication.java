package com.enterprise.app.rsocket_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.rsocket.Payload;
import io.rsocket.core.RSocketConnector;
import io.rsocket.transport.netty.client.TcpClientTransport;
import io.rsocket.util.DefaultPayload;
import reactor.core.publisher.Mono;

@SpringBootApplication
public class RsocketClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(RsocketClientApplication.class, args);


        // Conectarse al servidor TCP en localhost:7000
        var rSocket = RSocketConnector.create()
                .connect(TcpClientTransport.create("localhost", 7000))
                .block();

        // Enviar un mensaje tipo Request-Response
        Mono<String> respuesta = rSocket.requestResponse(DefaultPayload.create("Arnold"))
                                        .map(Payload::getDataUtf8);

        System.out.println("💬 Respuesta del servidor: " + respuesta.block());

        // Cerrar conexión
        rSocket.dispose();
	}

}
