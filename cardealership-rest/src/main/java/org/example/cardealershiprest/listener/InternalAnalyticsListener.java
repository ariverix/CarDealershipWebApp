package org.example.cardealershiprest.listener;

import org.example.eventscontract.events.CarRatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternalAnalyticsListener {

    private static final Logger log = LoggerFactory.getLogger(InternalAnalyticsListener.class);

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.demorest.analytics.log", durable = "true"),
                    exchange = @Exchange(name = "analytics-fanout", type = "fanout")
            )
    )
    public void logRating(CarRatedEvent event) {
        log.info("[INTERNAL] Оценён автомобиль ID={}, рейтинг: {} ({})",
                event.carId(), event.score(), event.verdict());
    }
}
