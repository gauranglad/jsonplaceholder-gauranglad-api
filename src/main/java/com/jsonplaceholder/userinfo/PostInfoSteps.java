package com.jsonplaceholder.userinfo;

import com.jsonplaceholder.constants.EndPoints;
import com.jsonplaceholder.model.PostPojo;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class PostInfoSteps {

    @Step
    public ValidatableResponse getAllPost() {
        return SerenityRest.given()
                .when()
                .get(EndPoints.POSTS)
                .then();
    }

    @Step
    public ValidatableResponse getPostByID(int id) {
        return SerenityRest.given()
                .pathParam("id", id)
                .when()
                .get(EndPoints.POSTS + EndPoints.GET_POST_BY_ID)
                .then();
    }


    @Step
    public ValidatableResponse createNewPost(String title, String body, int userID) {
        PostPojo postPojo = new PostPojo();
        postPojo.setTitle(title);
        postPojo.setBody(body);
        postPojo.setUserId(userID);
        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .when()
                .body(postPojo)
                .post(EndPoints.POSTS).then();
    }


    @Step
    public ValidatableResponse updatePost(String title, String body, int userID, int postID) {
        PostPojo postPojo = new PostPojo();
        postPojo.setTitle(title);
        postPojo.setBody(body);
        postPojo.setUserId(userID);
        postPojo.setId(postID);
        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .pathParam("id", postID)
                .body(postPojo)
                .log().body()
                .when()
                .put(EndPoints.POSTS + EndPoints.UPDATE_POST_BY_ID).then();
    }

    @Step
    public ValidatableResponse patchPost(String title, String body, int userID, int postID) {
        PostPojo postPojo = new PostPojo();
        postPojo.setTitle(title);
        postPojo.setBody(body);
        postPojo.setUserId(userID);
        postPojo.setId(postID);
        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .pathParam("id", postID)
                .body(postPojo)
                .log().body()
                .when()
                .patch(EndPoints.POSTS + EndPoints.UPDATE_POST_BY_ID).then();
    }

    @Step
    public ValidatableResponse deletePost() {
        return SerenityRest.given()
                .pathParam("id", 101)
                .when()
                .delete(EndPoints.POSTS + EndPoints.DELETE_POST_BY_ID).then();
    }


}
