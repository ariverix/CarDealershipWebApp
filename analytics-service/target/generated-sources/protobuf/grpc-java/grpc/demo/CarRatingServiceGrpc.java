package grpc.demo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: analytics.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CarRatingServiceGrpc {

  private CarRatingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "CarRatingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<grpc.demo.CarRatingRequest,
      grpc.demo.CarRatingResponse> getCalculateCarRatingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CalculateCarRating",
      requestType = grpc.demo.CarRatingRequest.class,
      responseType = grpc.demo.CarRatingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<grpc.demo.CarRatingRequest,
      grpc.demo.CarRatingResponse> getCalculateCarRatingMethod() {
    io.grpc.MethodDescriptor<grpc.demo.CarRatingRequest, grpc.demo.CarRatingResponse> getCalculateCarRatingMethod;
    if ((getCalculateCarRatingMethod = CarRatingServiceGrpc.getCalculateCarRatingMethod) == null) {
      synchronized (CarRatingServiceGrpc.class) {
        if ((getCalculateCarRatingMethod = CarRatingServiceGrpc.getCalculateCarRatingMethod) == null) {
          CarRatingServiceGrpc.getCalculateCarRatingMethod = getCalculateCarRatingMethod =
              io.grpc.MethodDescriptor.<grpc.demo.CarRatingRequest, grpc.demo.CarRatingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CalculateCarRating"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.demo.CarRatingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  grpc.demo.CarRatingResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CarRatingServiceMethodDescriptorSupplier("CalculateCarRating"))
              .build();
        }
      }
    }
    return getCalculateCarRatingMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CarRatingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceStub>() {
        @java.lang.Override
        public CarRatingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarRatingServiceStub(channel, callOptions);
        }
      };
    return CarRatingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CarRatingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceBlockingStub>() {
        @java.lang.Override
        public CarRatingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarRatingServiceBlockingStub(channel, callOptions);
        }
      };
    return CarRatingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CarRatingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CarRatingServiceFutureStub>() {
        @java.lang.Override
        public CarRatingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CarRatingServiceFutureStub(channel, callOptions);
        }
      };
    return CarRatingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void calculateCarRating(grpc.demo.CarRatingRequest request,
        io.grpc.stub.StreamObserver<grpc.demo.CarRatingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalculateCarRatingMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CarRatingService.
   */
  public static abstract class CarRatingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CarRatingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CarRatingService.
   */
  public static final class CarRatingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CarRatingServiceStub> {
    private CarRatingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarRatingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarRatingServiceStub(channel, callOptions);
    }

    /**
     */
    public void calculateCarRating(grpc.demo.CarRatingRequest request,
        io.grpc.stub.StreamObserver<grpc.demo.CarRatingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalculateCarRatingMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CarRatingService.
   */
  public static final class CarRatingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CarRatingServiceBlockingStub> {
    private CarRatingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarRatingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarRatingServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public grpc.demo.CarRatingResponse calculateCarRating(grpc.demo.CarRatingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalculateCarRatingMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CarRatingService.
   */
  public static final class CarRatingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CarRatingServiceFutureStub> {
    private CarRatingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CarRatingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CarRatingServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<grpc.demo.CarRatingResponse> calculateCarRating(
        grpc.demo.CarRatingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalculateCarRatingMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CALCULATE_CAR_RATING = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CALCULATE_CAR_RATING:
          serviceImpl.calculateCarRating((grpc.demo.CarRatingRequest) request,
              (io.grpc.stub.StreamObserver<grpc.demo.CarRatingResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getCalculateCarRatingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              grpc.demo.CarRatingRequest,
              grpc.demo.CarRatingResponse>(
                service, METHODID_CALCULATE_CAR_RATING)))
        .build();
  }

  private static abstract class CarRatingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CarRatingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return grpc.demo.AnalyticsProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CarRatingService");
    }
  }

  private static final class CarRatingServiceFileDescriptorSupplier
      extends CarRatingServiceBaseDescriptorSupplier {
    CarRatingServiceFileDescriptorSupplier() {}
  }

  private static final class CarRatingServiceMethodDescriptorSupplier
      extends CarRatingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CarRatingServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CarRatingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CarRatingServiceFileDescriptorSupplier())
              .addMethod(getCalculateCarRatingMethod())
              .build();
        }
      }
    }
    return result;
  }
}
