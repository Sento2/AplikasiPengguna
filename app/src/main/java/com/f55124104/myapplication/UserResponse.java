package com.f55124104.myapplication;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UserResponse {

    @SerializedName("users")
    private List<User> data;

    public List<User> getData() {
        return data;
    }
}