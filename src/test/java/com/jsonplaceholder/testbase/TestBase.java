package com.jsonplaceholder.testbase;

import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI="https://jsonplaceholder.typicode.com";
//        RestAssured.basePath= Path.POSTS;
    }
}