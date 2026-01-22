package grpc.demo;

import io.grpc.StatusRuntimeException;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GrpcClientRunner implements CommandLineRunner {

    @GrpcClient("car-service")
    private CarServiceGrpc.CarServiceBlockingStub carServiceStub;

    @Override
    public void run(String... args) {
        System.out.println("--- gRPC Клиент автосалона запущен ---");

        try {
            // 1. Создаем автомобиль
            System.out.println("--> Вызов CreateCar...");
            CreateCarRequest createRequest = CreateCarRequest.newBuilder()
                    .setBrand("Toyota")
                    .setModel("Camry")
                    .build();
            CreateCarResponse createResponse = carServiceStub.createCar(createRequest);
            String newCarId = createResponse.getCar().getCarId();
            System.out.println("<-- Автомобиль создан: " + createResponse.getCar().getBrand() + " " + createResponse.getCar().getModel());
            System.out.println("    ID: " + newCarId);

            // 2. Получаем детали автомобиля
            System.out.println("\n--> Вызов GetCarDetails...");
            GetCarDetailsRequest detailsRequest = GetCarDetailsRequest.newBuilder()
                    .setCarId(newCarId)
                    .build();
            GetCarDetailsResponse detailsResponse = carServiceStub.getCarDetails(detailsRequest);
            System.out.println("<-- Детали автомобиля:");
            for (CarDetails detail : detailsResponse.getDetailsList()) {
                System.out.println("    - " + detail.getName() + ": " + detail.getDescription());
            }

        } catch (StatusRuntimeException e) {
            System.err.println("!!! Ошибка gRPC: " + e.getStatus());
        }

        System.out.println("--- Клиент завершил работу ---");
    }
}
