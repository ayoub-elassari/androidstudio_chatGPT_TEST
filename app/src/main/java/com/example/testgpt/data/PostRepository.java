package com.example.testgpt.data;

import androidx.lifecycle.MutableLiveData;

import com.example.testgpt.model.PostModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PostRepository {

    private PostApi postApi;

    public PostRepository() {
        postApi = PostsClient.getApi();
    }

    /*public void getPosts(int userId,
                         MutableLiveData<List<PostModel>> data ,
                         MutableLiveData<Boolean> isLoading,
                         MutableLiveData<String> error) {

        // ✅ Start loading
        isLoading.setValue(true);

        //Call<List<PostModel>> call = postApi.getPostsByUser(userId);

        postApi.getPostsByUser(userId).enqueue(new Callback<List<PostModel>>() {
        //postApi.getPosts().enqueue(new Callback<List<PostModel>>() {
            @Override
            public void onResponse(Call<List<PostModel>> call, Response<List<PostModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.setValue(response.body());
                }else {
                    error.setValue("Something went wrong");
                }

                // ✅ Stop loading
                isLoading.setValue(false);
            }

            @Override
            public void onFailure(Call<List<PostModel>> call, Throwable t) {
                //data.setValue(null);
                // ✅ Stop loading even on failure
                error.setValue("Failed to load posts ::" +t.getMessage());
                isLoading.setValue(false);
            }
        });
    }*/

    public void getPosts(int userId,
                         int page,
                         int limit,
                         MutableLiveData<List<PostModel>> data,
                         MutableLiveData<Boolean> isLoading,
                         MutableLiveData<String> error) {

        isLoading.setValue(true);

        postApi.getPostsByUser(userId, page, limit)
                .enqueue(new Callback<List<PostModel>>() {

                    @Override
                    public void onResponse(Call<List<PostModel>> call, Response<List<PostModel>> response) {

                        isLoading.setValue(false);

                        if (response.isSuccessful() && response.body() != null) {
                            data.setValue(response.body()); // ONLY new page data
                        } else {
                            error.setValue("Something went wrong");
                        }
                    }

                    @Override
                    public void onFailure(Call<List<PostModel>> call, Throwable t) {
                        isLoading.setValue(false);
                        error.setValue("Failed to load posts :: " + t.getMessage());
                    }
                });
    }
}