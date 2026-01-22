package org.example.notificationservice.config;

import org.example.notificationservice.handler.CarUpdateWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final CarUpdateWebSocketHandler carUpdateHandler;

    public WebSocketConfig(CarUpdateWebSocketHandler carUpdateHandler) {
        this.carUpdateHandler = carUpdateHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(carUpdateHandler, "/ws/notifications")
                .setAllowedOrigins("*");
    }
}
