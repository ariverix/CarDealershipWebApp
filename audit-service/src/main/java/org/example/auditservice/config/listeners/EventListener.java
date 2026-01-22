package org.example.auditservice.config.listeners;

import com.rabbitmq.client.Channel;
import org.example.eventscontract.events.CarAddedEvent;
import org.example.eventscontract.events.CarDeletedEvent;
import org.example.eventscontract.events.CarRatedEvent;
import org.example.eventscontract.events.CustomerRegisteredEvent;
import org.example.eventscontract.events.EmployeeHiredEvent;
import org.example.eventscontract.events.SaleCreatedEvent;
import org.example.eventscontract.events.SaleDeletedEvent;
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
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


@Component
public class EventListener {

    private static final Logger log = LoggerFactory.getLogger(EventListener.class);
    private static final String EXCHANGE_NAME = "dealership-exchange";
    private static final String QUEUE_NAME = "audit-queue";
    private static final String DLX_EXCHANGE = "dlx-exchange";

    private final Set<Long> processedCarCreations = ConcurrentHashMap.newKeySet();

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(
                    name = QUEUE_NAME,
                    durable = "true",
                    arguments = {
                            @Argument(name = "x-dead-letter-exchange", value = DLX_EXCHANGE),
                            @Argument(name = "x-dead-letter-routing-key", value = "dlq.audit")
                    }
            ),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic", durable = "true"),
            key = "car.added"
    ))
    public void onCarAdded(@Payload CarAddedEvent event,
                           Channel channel,
                           @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            if (!processedCarCreations.add(event.carId())) {
                log.warn("Duplicate event received for carId: {}", event.carId());
                channel.basicAck(deliveryTag, false);
                return;
            }
            log.info("[AUDIT] Добавлен автомобиль: {} {} ({}) — цена {}$", event.brand(), event.model(), event.year(), event.price());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process car.added event: {}. Sending to DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(
                    name = QUEUE_NAME,
                    durable = "true",
                    arguments = {
                            @Argument(name = "x-dead-letter-exchange", value = DLX_EXCHANGE),
                            @Argument(name = "x-dead-letter-routing-key", value = "dlq.audit")
                    }
            ),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic", durable = "true"),
            key = "car.deleted"
    ))
    public void onCarDeleted(@Payload CarDeletedEvent event,
                             Channel channel,
                             @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("[AUDIT] Автомобиль ID={} удалён", event.carId());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process car.deleted event: {}. Sending to DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-customers", durable = "true"),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic"),
            key = "customer.registered"
    ))
    public void onCustomerRegistered(@Payload CustomerRegisteredEvent event,
                                     Channel channel,
                                     @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("[AUDIT] Зарегистрирован клиент: {} {} (тел. {})", event.firstName(), event.lastName(), event.phone());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process customer.registered event: {}", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-employees", durable = "true"),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic"),
            key = "employee.hired"
    ))
    public void onEmployeeHired(@Payload EmployeeHiredEvent event,
                                Channel channel,
                                @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("[AUDIT] Новый сотрудник: {} {} — должность: {}", event.firstName(), event.lastName(), event.position());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process employee.hired event: {}", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-sales", durable = "true"),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic"),
            key = "sale.created"
    ))
    public void onSaleCreated(@Payload SaleCreatedEvent event,
                              Channel channel,
                              @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("[AUDIT] Продажа ID={} → автомобиль={}, цена={}₽", event.saleId(), event.carId(), event.salePrice());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process sale.created event: {}", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-sales-delete", durable = "true"),
            exchange = @Exchange(name = EXCHANGE_NAME, type = "topic"),
            key = "sale.deleted"
    ))
    public void onSaleDeleted(@Payload SaleDeletedEvent event,
                              Channel channel,
                              @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("[AUDIT] Продажа ID={} удалена", event.saleId());
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process sale.deleted event: {}", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-queue.dlq", durable = "true"),
            exchange = @Exchange(name = DLX_EXCHANGE, type = "topic", durable = "true"),
            key = "dlq.audit"
    ))
    public void handleDlqMessages(Object failedMessage) {
        log.error("!!! Received message in DLQ: {}", failedMessage);
    }

    // Fanout Exchange listener
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "q.audit.analytics", durable = "true"),
            exchange = @Exchange(name = "analytics-fanout", type = "fanout")
    ))
    public void handleCarRating(CarRatedEvent event) {
        log.info("[AUDIT] Рейтинг автомобиля ID={}: {} ({})",
                event.carId(), event.score(), event.verdict());
    }
}