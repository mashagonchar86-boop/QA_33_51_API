package okhttp;

import com.google.gson.Gson;
import java.util.Random;
import dto.RegisterResponseDto;
import dto.RegisterRequestOkhttp;
import okhttp3.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class RegistrationTestsOkhttp {

    Gson gson = new Gson();
    public static final MediaType JSON = MediaType.get("application/json");
    OkHttpClient client = new OkHttpClient();

    @Test
    public void registrationSuccess() throws IOException {
        int i = new Random().nextInt(1000)+1000;
        RegisterRequestOkhttp registerRequestOkhttp = RegisterRequestOkhttp.builder()
                .username("olga555" + i + "@gmail.com")
                .password("m341339182P$")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(registerRequestOkhttp), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/registration/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        String responseBody = response.body().string();


        System.out.println(response.code());
        System.out.println(responseBody);
        Assert.assertEquals(response.code(), 200);
        Assert.assertNotNull(response.body());

        RegisterResponseDto responseDto =
                gson.fromJson(responseBody, RegisterResponseDto.class);

    }

    @Test
    public void registrationWrongEmail() throws IOException {
        int i = new Random().nextInt(1000)+1000;
        RegisterRequestOkhttp registerRequestOkhttp = RegisterRequestOkhttp.builder()
                .username("olga555" + i + "gmail.com")
                .password("m341339182P$")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(registerRequestOkhttp), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/registration/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        String responseBody = response.body().string();


        System.out.println(response.code());
        System.out.println(responseBody);
        Assert.assertEquals(response.code(), 400);
        Assert.assertNotNull(response.body());

        RegisterResponseDto responseDto =
                gson.fromJson(responseBody, RegisterResponseDto.class);

    }

    @Test
    public void registrationWrongPassword() throws IOException {
        int i = new Random().nextInt(1000)+1000;
        RegisterRequestOkhttp registerRequestOkhttp = RegisterRequestOkhttp.builder()
                .username("olga555" + i + "@gmail.com")
                .password("m525")
                .build();

        RequestBody body = RequestBody.create(gson.toJson(registerRequestOkhttp), JSON);
        Request request = new Request.Builder()
                .url("https://contactapp-telran-backend.herokuapp.com/v1/user/registration/usernamepassword")
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        String responseBody = response.body().string();


        System.out.println(response.code());
        System.out.println(responseBody);
        Assert.assertEquals(response.code(), 400);
        Assert.assertNotNull(response.body());

        RegisterResponseDto responseDto =
                gson.fromJson(responseBody, RegisterResponseDto.class);

    }
}
