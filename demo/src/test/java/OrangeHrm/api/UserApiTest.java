package OrangeHrm.api;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import core.BaseApiTest;
import core.ExtentListener;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import utils.JsonUtil;

@Listeners(ExtentListener.class)
public class UserApiTest extends BaseApiTest{
    String baseApi ="https://petstore.swagger.io/v2";

    @DataProvider(name ="userid")
    public Object[][] useridData(){
        return new Object[][] {
            {"id","123456"},
            {"id",""},
            {"id",null}
        };
    }

    @Test(dataProvider = "userid")
    public void put_UpdateUserWithValiduserid(String key , String value){
        String Api = baseApi + "/user/shaik";
        ExtentListener.LOG(Api);
        JsonObject body = JsonUtil.readJson("payload/users.json");
        JsonUtil.updateJson(body,key,value);
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        ExtentListener.LOG(body.toString());
        int code = request.body(body).put(Api).getStatusCode();
        ExtentListener.LOG("Api Response code "+code);
        Assert.assertEquals(code, 200);
    }

    @Test
    public void put_UpdateUserWithEmptyUserId(){
        String Api = baseApi + "/user/shaik";
        ExtentListener.LOG(Api);
        String body ="{\r\n" + //
                        "  \"id\": ,\r\n" + //
                        "  \"username\": \"Shaik_123\",\r\n" + //
                        "  \"firstName\": \"s\",\r\n" + //
                        "  \"lastName\": \"seshu\",\r\n" + //
                        "  \"email\": \"seshu@gmail.com\",\r\n" + //
                        "  \"password\": \"123456789\",\r\n" + //
                        "  \"phone\": \"1234567890\",\r\n" + //
                        "  \"userStatus\": 1\r\n" + //
                        "}";

        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        request.body(body);
        ExtentListener.LOG(body);
        int code = request.put(Api).getStatusCode();
        ExtentListener.LOG("Api Test code "+code);
        Assert.assertEquals(code, 400);
    }

    @Test
    public void put_UpdateUserByUsername(){
        String Api = baseApi + "/user/shaik";
        ExtentListener.LOG(Api);
        JsonObject body = JsonUtil.loadJsonFile("payload/users.json");
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        ExtentListener.LOG(body.toString());
        int code = request.body(body).put(Api).getStatusCode();
        ExtentListener.LOG("Api Test code "+code);
        Assert.assertEquals(code, 200);
    }

    // @Test 
    // public void jsonObject(){
    //     JsonObject body = JsonUtil.loadJsonFile("payload/users.json");
    //     String api = baseApi+"/user/shan";
    //     ExtentListener.LOG(api);
    //     RequestSpecification request = RestAssured.given();
    //     request.header("Content-Type", "application/json");
    //     ExtentListener.LOG(body.toString());
    //     int code = request.body(body).put(api).getStatusCode();
    //     ExtentListener.LOG("Api Test code "+code);
    //     Assert.assertEquals(code, 404);
    // }

    // @Test 
    // public void sampleContextProvider(ITestContext context){

    //     context.setAttribute(baseApi, context);
    // }

    
}
