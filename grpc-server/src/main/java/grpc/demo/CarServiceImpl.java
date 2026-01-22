package grpc.demo;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@GrpcService
public class CarServiceImpl extends CarServiceGrpc.CarServiceImplBase {

    private final ConcurrentMap<String, Car> cars = new ConcurrentHashMap<>();

    @Override
    public void createCar(CreateCarRequest request, StreamObserver<CreateCarResponse> responseObserver) {
        Car newCar = Car.newBuilder()
                .setCarId(UUID.randomUUID().toString())
                .setBrand(request.getBrand())
                .setModel(request.getModel())
                .build();

        cars.put(newCar.getCarId(), newCar);
        System.out.println("Создан автомобиль: " + newCar.getBrand() + " " + newCar.getModel());

        CreateCarResponse response = CreateCarResponse.newBuilder()
                .setCar(newCar)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getCarDetails(GetCarDetailsRequest request, StreamObserver<GetCarDetailsResponse> responseObserver) {
        String carId = request.getCarId();
        System.out.println("Запрошены детали для автомобиля: " + carId);

        CarDetails detail1 = CarDetails.newBuilder()
                .setDetailId("d1")
                .setName("Двигатель")
                .setDescription("V6 3.0L Turbo")
                .build();

        CarDetails detail2 = CarDetails.newBuilder()
                .setDetailId("d2")
                .setName("Коробка передач")
                .setDescription("Автоматическая 8-ступенчатая")
                .build();

        GetCarDetailsResponse response = GetCarDetailsResponse.newBuilder()
                .addAllDetails(List.of(detail1, detail2))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
