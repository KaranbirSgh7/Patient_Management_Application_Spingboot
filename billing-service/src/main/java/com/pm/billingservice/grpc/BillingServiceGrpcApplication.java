package com.pm.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponce;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class BillingServiceGrpcApplication extends BillingServiceImplBase{

    Logger log=LoggerFactory.getLogger(BillingServiceGrpcApplication.class);
    @Override
    public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponce> responseObserver) {

        log.info("request :{}", request.toString());


        BillingResponce billingResponce=BillingResponce.newBuilder()
                .setAccountId("12345")
                .setStatus("ACTIVE").build();

        responseObserver.onNext(billingResponce);
        responseObserver.onCompleted();

    }
}
