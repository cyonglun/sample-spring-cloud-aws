package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.cloud.aws.region.static=us-east-1",
        "spring.cloud.aws.credentials.access-key=test",
        "spring.cloud.aws.credentials.secret-key=test"
})
class S3ServiceTest {

    @Autowired
    private S3Service s3Service;

    @Test
    void testS3AsyncClientInjection() {
        // This test should fail with the error:
        // No qualifying bean of type 'software.amazon.awssdk.services.s3.S3AsyncClient'
        assertNotNull(s3Service);
        assertNotNull(s3Service.getClientInfo());
    }
}