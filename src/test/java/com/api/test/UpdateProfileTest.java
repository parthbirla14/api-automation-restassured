package com.api.test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateProfileTest {

    @Test
    public void UpdateProfileTest() {

        AuthService authService = new AuthService();
        Response response = authService.login(new LoginRequest("parthbirla", "paarth@123"));
        LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println("------------------------------------------------------------");

        UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
        response = userProfileManagementService.getProfile(loginResponse.getToken());
        System.out.println(response.asPrettyString());
        UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
        Assert.assertEquals(userProfileResponse.getUsername(), "parthbirla");;

        System.out.println("------------------------------------------------------------");
        ProfileRequest profileRequest = new ProfileRequest.Builder()
                .firstName("parth")
                .lastName("birla")
                .email("birlaparth14@gmail.com")
                .mobileNumber("9755999968")
                .build();


        response=	userProfileManagementService.updateProfile(loginResponse.getToken(), profileRequest);
        System.out.println(response.asPrettyString());
    }
}



