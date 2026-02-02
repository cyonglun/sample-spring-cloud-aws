package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3AsyncClient;

@Service
public class S3Service {

    private final S3AsyncClient s3AsyncClient;

    @Autowired
    public S3Service(S3AsyncClient s3AsyncClient) {
        this.s3AsyncClient = s3AsyncClient;
    }

    public String getClientInfo() {
        return "S3AsyncClient: " + s3AsyncClient.getClass().getSimpleName();
    }
}