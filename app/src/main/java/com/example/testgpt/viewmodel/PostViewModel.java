package com.example.testgpt.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;

import com.example.testgpt.data.PostRepository;
import com.example.testgpt.model.PostModel;

import java.util.ArrayList;
import java.util.List;

public class PostViewModel extends ViewModel {

    private MutableLiveData<List<PostModel>> posts = new MutableLiveData<>();

    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    private MutableLiveData<String> error = new MutableLiveData<>();
    private PostRepository repository = new PostRepository();

    private int currentPage = 1;
    private final int LIMIT = 3;
    private boolean isLastPage = false;
    private boolean isLoadingMore = false;

    public MutableLiveData<List<PostModel>> getPosts() {
        return posts;
    }

    /*public void loadPosts(int userId) {
        //repository.getPosts(posts);
        repository.getPosts(userId, posts, isLoading, error);
    }*/

    /*public void loadPosts(int userId) {
        if (Boolean.TRUE.equals(isLoading.getValue())) return;

        isLoading.setValue(true);

        repository.getPosts(userId, currentPage, newPosts -> {
            List<PostModel> currentList = posts.getValue();
            if (currentList == null) currentList = new ArrayList<>();

            currentList.addAll(newPosts);
            posts.postValue(currentList);

            isLoading.postValue(false);
            isLoadingMore = false;

            if (newPosts.isEmpty()) {
                isLastPage = true;
            } else {
                currentPage++;
            }

        }, isLoading, error);
    }*/
    public void loadPosts(int userId) {

        if (Boolean.TRUE.equals(isLoading.getValue())) return;

        MutableLiveData<List<PostModel>> newPostsLiveData = new MutableLiveData<>();

        repository.getPosts(userId, currentPage, LIMIT,
                newPostsLiveData, isLoading, error);

        /*newPostsLiveData.observeForever(newPosts -> {

            if (newPosts == null) return;

            List<PostModel> currentList = posts.getValue();
            if (currentList == null) currentList = new ArrayList<>();

            currentList.addAll(newPosts);
            posts.setValue(currentList);

            isLoadingMore = false;

            if (newPosts.isEmpty()) {
                isLastPage = true;
            } else {
                currentPage++;
            }
        });*/
        Observer<List<PostModel>> observer = new Observer<List<PostModel>>() {
            @Override
            public void onChanged(List<PostModel> newPosts) {

                if (newPosts == null) return;

                List<PostModel> currentList = posts.getValue();
                if (currentList == null) currentList = new ArrayList<>();

                currentList.addAll(newPosts);
                posts.setValue(currentList);

                isLoadingMore = false;

                if (newPosts.isEmpty()) {
                    isLastPage = true;
                } else {
                    currentPage++;
                }

                // ✅ VERY IMPORTANT: remove observer to avoid memory leak
                newPostsLiveData.removeObserver(this);
            }
        };

        newPostsLiveData.observeForever(observer);

    }

    public void loadMore(int userId) {
        if (isLoadingMore || isLastPage) return;

        isLoadingMore = true;
        loadPosts(userId);
    }

    public MutableLiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public MutableLiveData<String> getError() {
        return error;
    }
}