package com.jsonplaceholder.cucumber.steps;

import com.jsonplaceholder.userinfo.PostInfoSteps;
import com.jsonplaceholder.utils.TestUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;

public class JsonCrud {
    @Steps
    PostInfoSteps steps;
    static String title = TestUtils.getRandomValue() + "testuser title";
    static String body = TestUtils.getRandomValue() + "body testing paragraph";
    static int postID;

    @Given("Json Placeholder post application is running")
    public void jsonPlaceholderProductsApplicationIsRunning() {
    }

    @When("I create post with title body and userId")
    public void iCreatePostWithTitleBodyAndUserId() {
        ValidatableResponse response = steps.createNewPost(title, body, 1);
        response.log().all().statusCode(201);
        postID = response.extract().path("id");
    }

    @And("I update the post with title body and userId")
    public void iUpdateThePostWithTiteBodyAndUserId() {
        title="Update"+title;
        ValidatableResponse response =steps.updatePost(title,body,1,101);
        response.log().all().statusCode(200);
    }

    @And("I patching record with title")
    public void iPatchingRecordWithTitle() {
        title="Update"+title;
        ValidatableResponse response =steps.patchPost(title,body,1,101);
        response.log().all().statusCode(200);
    }

    @And("I delete the record")
    public void iDeleteTheRecord() {
        ValidatableResponse response =steps.deletePost();
        response.log().all().statusCode(200);
    }
}
