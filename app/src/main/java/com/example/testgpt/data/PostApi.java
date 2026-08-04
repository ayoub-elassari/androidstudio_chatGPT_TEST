package com.example.testgpt.data;

import com.example.testgpt.model.PostModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface PostApi {

    @GET("posts")
    Call<List<PostModel>> getPosts();

    @GET("posts")
    Call<List<PostModel>> getPostsByUser(@Query("userId") int userId);


    @GET("posts")
    Call<List<PostModel>> getPostsByUser(
            @Query("userId") int userId,
            @Query("_page") int page,
            @Query("_limit") int limit
    );
}