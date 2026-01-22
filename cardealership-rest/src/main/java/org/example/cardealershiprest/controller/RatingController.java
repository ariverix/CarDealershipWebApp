package org.example.cardealershiprest.controller;

import grpc.demo.CarRatingRequest;
import grpc.demo.CarRatingResponse;
import grpc.demo.CarRatingServiceGrpc;
import io.grpc.StatusRuntimeException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.example.cardealershiprest.config.RabbitMQConfig;
import org.example.eventscontract.events.CarRatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "rating", description = "Рейтинг автомобилей")
@RestController
@RequestMapping("/api/cars")
public class RatingController {

    @GrpcClient("analytics-service")
    private CarRatingServiceGrpc.CarRatingServiceBlockingStub analyticsStub;

    private final RabbitTemplate rabbitTemplate;

    public RatingController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Operation(summary = "Рассчитать рейтинг автомобиля")
    @PostMapping("/{id}/rate")
    public String rateCar(@PathVariable Long id) {
        try {
            // 1. Вызов gRPC сервиса аналитики
            CarRatingRequest request = CarRatingRequest.newBuilder()
                    .setCarId(id)
                    .setCategory("General")
                    .build();
            CarRatingResponse grpcResponse = analyticsStub.calculateCarRating(request);

            // 2. Отправка события в Fanout Exchange
            CarRatedEvent event = new CarRatedEvent(
                    grpcResponse.getCarId(),
                    grpcResponse.getRatingScore(),
                    grpcResponse.getVerdict()
            );

            // Для Fanout routingKey не важен
            rabbitTemplate.convertAndSend(RabbitMQConfig.FANOUT_EXCHANGE, "", event);

            return "Rating: " + grpcResponse.getRatingScore() + " (" + grpcResponse.getVerdict() + ")";

        } catch (StatusRuntimeException e) {
            return "Rating: -1 (analytics service unavailable)";
        }
    }
}
