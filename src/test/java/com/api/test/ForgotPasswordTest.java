package com.api.test;

import com.api.base.AuthService;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class ForgotPasswordTest {
    @Test(description = "Verify if forgot-password api working ...")
    public void forgotPasswordTest() {
        AuthService authService = new AuthService();
       Response response=  authService.forgotPassword("birlaparth14@gmail.com");
        System.out.println(response.asPrettyString());

    }
}
