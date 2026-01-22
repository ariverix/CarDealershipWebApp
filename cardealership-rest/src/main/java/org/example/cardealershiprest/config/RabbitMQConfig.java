package org.example.cardealershiprest.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "dealership-exchange";
    public static final String FANOUT_EXCHANGE = "analytics-fanout";

    public static final String RK_SALE_CREATED = "sale.created";
    public static final String RK_SALE_DELETED = "sale.deleted";
    public static final String RK_CAR_ADDED = "car.added";
    public static final String RK_CAR_DELETED = "car.deleted";
    public static final String RK_CUSTOMER_REGISTERED = "customer.registered";
    public static final String RK_EMPLOYEE_HIRED = "employee.hired";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public FanoutExchange analyticsFanoutExchange() {
        return new FanoutExchange(FANOUT_EXCHANGE, true, false);
    }

    @Bean
    public Jackson2JsonMessageConverter converter() {
        return new Jackson2JsonMessageConverter(new ObjectMapper().findAndRegisterModules());
    }

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory factory) {
        return new RabbitAdmin(factory);
    }

    @Bean
    public RabbitTemplate template(ConnectionFactory factory, Jackson2JsonMessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(factory);
        template.setExchange(EXCHANGE_NAME);
        template.setMessageConverter(converter);
        template.setConfirmCallback((correlationData, ack, cause) -> {
            if (!ack) {
                System.out.println("NACK: Message delivery failed! " + cause);
            }
        });
        template.setReturnsCallback(returnedMessage ->
                System.out.println("Return callback: message was not delivered to queue: " + returnedMessage));
        return template;
    }
}
