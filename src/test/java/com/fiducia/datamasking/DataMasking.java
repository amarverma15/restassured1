package com.fiducia.datamasking;
import static io.restassured.RestAssured.*;

import com.restassured.pojoclassutility.ProjectPojo;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;

public class DataMasking {
    public static void main(String[] args) {
        ProjectPojo p = new ProjectPojo("Suravi", "Suravi12345", "created", 0);

        given()
            .config(RestAssured.config.logConfig(
                LogConfig.logConfig().blacklistHeader("Content-Type")))
            .log().all()
            .body(p)
            .contentType(ContentType.JSON)
        .when()
            .post("http://49.249.28.218:8091/addProject")
        .then()
            .log().all();
    }
}
