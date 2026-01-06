package com.jsonplaceholder.postInfo;

import com.jsonplaceholder.testbase.TestBase;
import com.jsonplaceholder.userinfo.PostInfoSteps;
import com.jsonplaceholder.utils.TestUtils;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(SerenityRunner.class)
public class JsonPlaceholderCrudTest extends TestBase {

    @Steps
    PostInfoSteps steps;
    static String title = TestUtils.getRandomValue() + "testuser title";
    static String body = TestUtils.getRandomValue() + "body testing paragraph";
    static int postID;
    static int userID=2;
    @Test
    public void test001() {
        ValidatableResponse response = steps.getAllPost();
        response.log().all().statusCode(200);
    }

    @Test
    public void test002() {
        ValidatableResponse response = steps.getPostByID(1);
        response.log().all().statusCode(200);
    }

    @Test
    public void test003() {
        ValidatableResponse response = steps.createNewPost(title, body, userID);
        response.log().all().statusCode(201);
        postID = response.extract().path("id");
    }

    @Test
    public void test004(){
        title="Update"+title;
        ValidatableResponse response =steps.updatePost(title,body,userID,101);
        response.log().all().statusCode(200);
    }

    @Test
    public void test005(){
        ValidatableResponse response =steps.deletePost();
        response.log().all().statusCode(200);
    }
}
