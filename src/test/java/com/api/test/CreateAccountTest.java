package com.api.test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateAccountTest {
    @Test(description = "Verify if SignUp api working ...")
    public void createAccountTest() {
     SignUpRequest signUpRequest =  new SignUpRequest.Builder()
               .userName("Asdasdasd")
               .email("omi@yopmail.com")
               .password("omi@123")
               .firstName("omii")
               .lastName("patill")
               .mobileNumber("94250559999")
               .build();

        AuthService authService= new AuthService();
       Response response= authService.signUp(signUpRequest);
       // System.out.println(response.asPrettyString());
        Assert.assertEquals(response.asPrettyString(),"User registered successfully!");

        Assert.assertEquals(response.statusCode(),200);

    }
}