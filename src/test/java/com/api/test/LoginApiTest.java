package com.api.test;

import com.api.base.AuthService;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.runner.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest {

    @Test(description  = "Verify if login api working ...")
    public void loginTest(){
       /* RestAssured.baseURI="http://64.227.160.186:8080";
       RequestSpecification x =RestAssured.given();
         RequestSpecification y = x.header("Content-Type","application/json");
        RequestSpecification z = y.body("{\"username\":\"parthbirla\",\"password\":\"Paarth@123\"}");
        Response response= z.post("/api/auth/login");
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(),2010);*/



    }
}
