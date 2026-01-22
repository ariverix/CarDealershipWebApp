package org.example.statisticsservice.listener;

import com.rabbitmq.client.Channel;
import org.example.eventscontract.events.CarAddedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Argument;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CarStatisticsListener {

    private static final Logger log = LoggerFactory.getLogger(CarStatisticsListener.class);
    private static final String EXCHANGE_NAME = "dealership-exchange";

    private final Map<Long, String> carsById = new ConcurrentHashMap<>();

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(
                    name = "statistics-cars",
                    durable = "true",
                    arguments = {
                            @Argument(name = "x-dead-letter-exchange", value = "dlx-exchange"),
                            @Argument(name = "x-dead-letter-routing-key", value = "dlq.statistics")
                    }
            ),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic", durable = "true"),
            key = "car.added"
    ))
    public void onCarAdded(@Payload CarAddedEvent event,
                           Channel channel,
                           @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            carsById.put(event.carId(), event.brand() + " " + event.model());
            log.info("[STAT] Получено новое авто: {} — всего в статистике: {}", carsById.get(event.carId()), carsById.size());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Не удалось обработать событие car.added: {}. Отправляем в DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "statistics-cars.dlq", durable = "true"),
            exchange = @Exchange(name = "dlx-exchange", type = "topic", durable = "true"),
            key = "dlq.statistics"
    ))
    public void handleDlq(Object failedMessage) {
        log.error("[STAT] Сообщение попало в DLQ: {}", failedMessage);
    }
}