package com.api.test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginApiTest3 {

    @Test (description = "Verify if login api working ...")
    public void loginTest(){

        LoginRequest loginRequest = new LoginRequest("parthbirla", "Paarth@123");

        AuthService authService = new AuthService();

        Response response = authService.login(loginRequest);

       //System.out.println(response.asPrettyString());

     //De-serialize

       LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println(loginResponse.getToken());
        System.out.println(loginResponse.getEmail());
        System.out.println(loginResponse.getId());

        Assert.assertTrue(loginResponse.getToken() !=null);
        Assert.assertEquals(loginResponse.getEmail(),"birlaparth14@gmail.com");
        Assert.assertEquals(loginResponse.getId(),4660);
    }
}
