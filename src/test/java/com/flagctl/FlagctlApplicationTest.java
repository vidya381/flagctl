package com.flagctl;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class FlagctlApplicationTest {

    @Test
    void healthEndpointShouldBeReachable() {
        given()
            .when().get("/q/health")
            .then()
            .statusCode(200);
    }
}
