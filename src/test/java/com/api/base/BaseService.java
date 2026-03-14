package com.api.base;

import static io.restassured.RestAssured.*;

import com.api.models.request.LoginRequest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService {//wrapper for Rest Assured
    //responsible handling base url and Request ,Response

    private  static final String BASE_URL ="http://64.227.160.186:8080";
    private RequestSpecification requestSpecification;

    public BaseService()
    {
        requestSpecification = given().baseUri(BASE_URL);
    }
    //SetAuthToken
    protected void setAuthToken(String token){
        requestSpecification = requestSpecification
                .header("Authorization", "Bearer " + token);
    }


    protected Response getRequest(String endpoint)
    {
        return  requestSpecification.get(endpoint);
    }
        protected Response postRequest(Object payLoad, String endPoint)
        {

       return requestSpecification.contentType(ContentType.JSON).body(payLoad).post(endPoint);

        }

         protected Response putRequest(Object payLoad, String endPoint)
         {

        return requestSpecification.contentType(ContentType.JSON).body(payLoad).put(endPoint);

         }
    protected Response postRequest(String baseUrl, Object payload, String endpoint) {
        return requestSpecification.baseUri(baseUrl).contentType(ContentType.JSON).body(payload).post(endpoint);
    }
}



