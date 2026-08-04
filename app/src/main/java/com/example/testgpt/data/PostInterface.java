package com.example.testgpt.data;


import com.example.testgpt.model.PostModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface PostInterface {

    @GET("posts")
    Call<List<PostModel>> getPosts();
}
