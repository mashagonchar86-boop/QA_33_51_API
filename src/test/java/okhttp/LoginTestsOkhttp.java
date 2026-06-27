package okhttp;

import com.google.gson.Gson;
import dto.AuthRequestDto;
import dto.AuthResponseDto;
import dto.ErrorDto;
import okhttp3.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

public class LoginTestsOkhttp {

    Gson gson = new Gson();
    public static final MediaType JSON = MediaType.get("application/json");
    OkHttpClient client = new OkHttpClient();


    @Test
    public void loginSuccess() throws IOException {
        AuthRequestDto auth = AuthRequestDto.builder()
                .username("roma123@gmail.com")
                .password("m341339182P$")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        System.out.println("Code: " + response.code());
        Assert.assertTrue(response.isSuccessful());
        Assert.assertEquals(response.code(), 200);


        String responseBody = response.body().string();
        AuthResponseDto responseDto = gson.fromJson(responseBody, AuthResponseDto.class);
        System.out.println(responseDto.getToken());

    }

    @Test
    public void loginWrongEmail() throws IOException {
        AuthRequestDto auth = AuthRequestDto.builder()
                .username("roma123gmail.com")
                .password("m341339182P$")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        System.out.println("Code: " + response.code());
        Assert.assertFalse(response.isSuccessful());
        Assert.assertEquals(response.code(), 401);

        ErrorDto errorDto = gson.fromJson(response.body().string(), ErrorDto.class);
        Assert.assertEquals(errorDto.getStatus(), 401);
        Assert.assertEquals(errorDto.getMessage(), "Login or Password incorrect");
        Assert.assertEquals(errorDto.getPath(), "/v1/user/login/usernamepassword");

    }

    @Test
    public void loginWrongPassword() throws IOException {
        AuthRequestDto auth = AuthRequestDto.builder()
                .username("roma123@gmail.com")
                .password("m341339182P1")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        System.out.println("Code: " + response.code());
        Assert.assertFalse(response.isSuccessful());
        Assert.assertEquals(response.code(), 401);

        ErrorDto errorDto = gson.fromJson(response.body().string(), ErrorDto.class);
        Assert.assertEquals(errorDto.getStatus(), 401);
        Assert.assertEquals(errorDto.getMessage(), "Login or Password incorrect");
        Assert.assertEquals(errorDto.getPath(), "/v1/user/login/usernamepassword");


    }

    @Test
    public void loginUnregisteredUser() throws IOException {
        AuthRequestDto auth = AuthRequestDto.builder()
                .username("rima123@gmail.com")
                .password("m341339182P$")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(auth), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/login/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        System.out.println("Code: " + response.code());
        Assert.assertFalse(response.isSuccessful());
        Assert.assertEquals(response.code(), 401);


        ErrorDto errorDto = gson.fromJson(response.body().string(), ErrorDto.class);
        Assert.assertEquals(errorDto.getStatus(), 401);
        Assert.assertEquals(errorDto.getMessage(), "Login or Password incorrect");
        Assert.assertEquals(errorDto.getPath(), "/v1/user/login/usernamepassword");

    }
}
