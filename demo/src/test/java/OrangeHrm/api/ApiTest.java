package OrangeHrm.api;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import core.BaseApiTest;
import core.ExtentListener;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.EnvConfig;

public class ApiTest extends BaseApiTest{

    String baseApi;

    @BeforeClass
    public void loadBaseApi() {
        baseApi = EnvConfig.getValue("baseapi");
    }

    @Test
    public void verifyAPI() {
        // get the status code
        String api = "http://www.orangehrm.com/";
        System.out.println(RestAssured.given().get(api).getStatusCode());
    }

    @Test
    public void getPetApiTest() {
        String api = baseApi + "/pet/findByStatus?status=available";
        System.out.println(RestAssured.given().get(api).getStatusCode());
    }

    @Test
    public void postPetApiTest() {
        String body = "{\r\n" + //
                "  \"id\": 0,\r\n" + //
                "  \"category\": {\r\n" + //
                "    \"id\": 0,\r\n" + //
                "    \"name\": \"string\"\r\n" + //
                "  },\r\n" + //
                "  \"name\": \"doggie\",\r\n" + //
                "  \"photoUrls\": [\r\n" + //
                "    \"string\"\r\n" + //
                "  ],\r\n" + //
                "  \"tags\": [\r\n" + //
                "    {\r\n" + //
                "      \"id\": 0,\r\n" + //
                "      \"name\": \"string\"\r\n" + //
                "    }\r\n" + //
                "  ],\r\n" + //
                "  \"status\": \"available\"\r\n" + //
                "}";
        String api = baseApi + "/pet";
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        System.out.println(request.body(body).post(api).getStatusCode());
    }

    @Test
    public void getStoreInventoryApi() {
        String storeApi = baseApi + "/store/inventory";
        System.out.println(RestAssured.given().get(storeApi).getStatusCode());
        System.out.println(RestAssured.given().get(storeApi).asPrettyString());
    }

    @Test
    public void postStoreOrderApi() {
        Response response = createStoreOrder(nextStoreOrderId());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void getStoreId() {
        int orderId = nextStoreOrderId();
        Response createResponse = createStoreOrder(orderId);
        Assert.assertEquals(createResponse.getStatusCode(), 200);

        Response response = RestAssured.given().get(baseApi + "/store/order/" + orderId);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), orderId);
    }

    @Test
    public void deleteStoreId() {
        int orderId = nextStoreOrderId();
        Response createResponse = createStoreOrder(orderId);
        Assert.assertEquals(createResponse.getStatusCode(), 200);

        String deleteUrl = baseApi + "/store/order/" + orderId;
        ExtentListener.LOG(deleteUrl);
        int code = RestAssured.given().delete(deleteUrl).getStatusCode();
        Assert.assertEquals(code, 200);
    }

    private int nextStoreOrderId() {
        return (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
    }

    private Response createStoreOrder(int orderId) {
        String body = "{\r\n" +
                "  \"id\": " + orderId + ",\r\n" +
                "  \"petId\": 0,\r\n" +
                "  \"quantity\": 1,\r\n" +
                "  \"status\": \"placed\",\r\n" +
                "  \"complete\": true\r\n" +
                "}";

        return RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body)
                .post(baseApi + "/store/order");
    }
}
