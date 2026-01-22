package org.example.notificationservice.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class CarUpdateWebSocketHandler extends TextWebSocketHandler {

    private static final Logger log = LoggerFactory.getLogger(CarUpdateWebSocketHandler.class);

    // Потокобезопасный список
    private final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.add(session);
        log.info("New WebSocket: {}", session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session);
        log.info("Closed WebSocket: {}", session.getId());
    }

    /**
     * ГЛАВНЫЙ МЕТОД - вызывается из RabbitMQ Listener
     * Теперь возвращает int (кол-во отправок)
     */
    public int broadcast(String message) {
        int count = 0;
        for (WebSocketSession session : sessions) {
            if (session.isOpen()) {
                try {
                    synchronized (session) {
                        session.sendMessage(new TextMessage(message));
                        count++;
                    }
                } catch (IOException e) {
                    log.error("Error sending to {}", session.getId(), e);
                }
            }
        }
        return count;
    }

    public int getActiveConnections() {
        return sessions.size();
    }
}