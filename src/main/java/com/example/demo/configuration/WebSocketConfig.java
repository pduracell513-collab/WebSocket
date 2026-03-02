package com.example.demo.configuration; // Ajustado a tu estructura actual

import com.example.demo.handlers.SocketConnectionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry webSocketHandlerRegistry) {
        // Registramos el handler que creaste antes
        // El endpoint será "/hello", que es el que usarás en el cliente (JS)
        webSocketHandlerRegistry
            .addHandler(new SocketConnectionHandler(), "/hello")
            .setAllowedOrigins("*"); // Permite conexiones desde cualquier origen
    }
}
