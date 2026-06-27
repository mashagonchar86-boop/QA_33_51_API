package okhttp;

import com.google.gson.Gson;
import dto.AuthRequestDto;
import dto.AuthResponseDto;
import dto.ContactDto;
import dto.DeleteByIdResponseDto;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Random;

import static okhttp.LoginTestsOkhttp.JSON;

public class DeteleContactByIDOkhttp {
    String token = "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoicm9tYTEyM0BnbWFpbC5jb20iLCJpc3MiOiJSZWd1bGFpdCIsImV4cCI6MTc4MzA5OTEwMSwiaWF0IjoxNzgyNDk5MTAxfQ.dY_jHGV3_SRMdu_Sp2e_swcd5HZDxjCKzVC44lICkEY";
    Gson gson = new Gson();
    OkHttpClient client = new OkHttpClient();
    String id;

    @BeforeMethod
    public void preCondition() throws IOException {
        //login:
        AuthRequestDto auth = AuthRequestDto.builder()
                .username("roma123@gmail.com")
                .password("m341339182P$")
                .build();

        Request loginRequest = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword")
                .post(RequestBody.create(gson.toJson(auth), JSON))
                .build();
        Response loginResponse = client.newCall(loginRequest).execute();
        String loginBody = loginResponse.body().string();
        token = gson.fromJson(loginBody, AuthResponseDto.class).getToken();

        int i = new Random().nextInt(1000) + 1000;

        ContactDto contact = ContactDto.builder()
                .name("Katya")
                .lastName("Petrov")
                .phone("0501234567" + i)
                .email("katya" + System.currentTimeMillis() + i + "@mail.com")
                .address("Haifa")
                .description("friend")
                .build();


        // create contact:
        Request addRequest = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/contacts")
                .addHeader("Authorization", token)
                .post(RequestBody.create(gson.toJson(contact), JSON))
                .build();

        Response addResponse = client.newCall(addRequest).execute();
        System.out.println(addResponse.code());
        String responseBody = addResponse.body().string();
        System.out.println(responseBody);

        // get id:
        id = responseBody.split("ID: ")[1].replace("\"}", "").trim();
        System.out.println("Contact id = " + id);
    }


    @Test
    public void deleteContactByIdSuccess2() throws IOException {
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/contacts/" + id)
                .delete()
                .addHeader("Authorization", token)
                .build();
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        System.out.println("STATUS = " + response.code());
        System.out.println("BODY = " + body);
        System.out.println("TOKEN = " + token);
        System.out.println("ID = " + id);
        System.out.println("URL = " +
                "https://contactapp-telran-backend.herokuapp.com/v1/contacts/" + id);

        Assert.assertEquals(response.code(), 200);
        DeleteByIdResponseDto dto = gson.fromJson(body, DeleteByIdResponseDto.class);
        System.out.println(dto.getMessage());
        Assert.assertEquals(dto.getMessage(), "Contact was deleted!");
        Assert.assertNotNull(token);
        Assert.assertNotNull(id);
    }

//    @Test
//    public void deleteContactByIdSuccess() throws IOException {
//        Request request = new Request.Builder()
//                .url("https://contactapp-telran-backend.herokuapp.com/v1/contacts/fd2971f2-6ae6-4fa6-be2e-41182cf1f94c")
//                .delete()
//                .addHeader("Authorization", token)
//                .build();
//        Response response = client.newCall(request).execute();
//        String body = response.body().string();
//
//        Assert.assertEquals(response.code(), 200);
//        DeleteByIdResponseDto dto = gson.fromJson(response.body().string(), DeleteByIdResponseDto.class);
//        System.out.println(dto.getMessage());
//        Assert.assertEquals(dto.getMessage(), "Contact was deleted!");
//    }
}

//fd2971f2-6ae6-4fa6-be2e-41182cf1f94c
//        Simon
//67894561193
