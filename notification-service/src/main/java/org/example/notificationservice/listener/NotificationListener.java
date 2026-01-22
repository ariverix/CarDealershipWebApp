package org.example.notificationservice.listener;

import org.example.eventscontract.events.CarRatedEvent;
import org.example.notificationservice.handler.CarUpdateWebSocketHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);
    private final CarUpdateWebSocketHandler notificationHandler;

    public NotificationListener(CarUpdateWebSocketHandler notificationHandler) {
        this.notificationHandler = notificationHandler;
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.notifications.browser", durable = "true"),
                    exchange = @Exchange(name = "analytics-fanout", type = "fanout")
            )
    )
    public void handleCarRatedEvent(CarRatedEvent event) {
        log.info("Received from RabbitMQ: {}", event);

        // Формируем JSON для браузера
        String message = String.format(
                "{\"type\": \"CAR_RATING\", \"carId\": %d, \"score\": %d, \"verdict\": \"%s\"}",
                event.carId(), event.score(), event.verdict()
        );

        // Отправляем в WebSocket
        notificationHandler.broadcast(message);
    }
}
