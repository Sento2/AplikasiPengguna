package com.f55124104.myapplication;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("users")
    Call<UserResponse> getListUsers();
}
