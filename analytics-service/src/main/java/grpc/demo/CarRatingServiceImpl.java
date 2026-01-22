package grpc.demo;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class CarRatingServiceImpl extends CarRatingServiceGrpc.CarRatingServiceImplBase {

    @Override
    public void calculateCarRating(CarRatingRequest request,
                                   StreamObserver<CarRatingResponse> responseObserver) {
        System.out.println("Расчет рейтинга для автомобиля ID: " + request.getCarId());

        int score = (int) (Math.random() * 100);
        String verdict = score > 50 ? "GOOD" : "BAD";

        CarRatingResponse response = CarRatingResponse.newBuilder()
                .setCarId(request.getCarId())
                .setRatingScore(score)
                .setVerdict(verdict)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
