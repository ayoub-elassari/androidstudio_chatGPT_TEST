package com.example.testgpt.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.testgpt.R;
import com.example.testgpt.ui.posts.PostAdapter.PostAdapter;
import com.example.testgpt.viewmodel.PostViewModel;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import java.util.ArrayList;

public class PostsActivity extends AppCompatActivity {


    public static final String EXTRA_USER_ID = "USER_ID";
    private PostViewModel viewModel;
    private PostAdapter adapter;

    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_posts);

        RecyclerView recyclerView = findViewById(R.id.recyclerPosts);
        int userId = getIntent().getIntExtra(EXTRA_USER_ID, -1);
        if (userId == -1) {
            // something went wrong
            Log.e("POSTActivity", "User Id is null");
            return;
        }else {
            Toast.makeText(this, "UserId = " + userId, Toast.LENGTH_SHORT).show();
        }

        adapter = new PostAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(PostViewModel.class);

        // 🔥 Observe data
        viewModel.getPosts().observe(this, posts -> {
            adapter.setPosts(posts);
        });

        progressBar = findViewById(R.id.progressBar);
        viewModel.getIsLoading().observe(this, isLoading -> {
            //progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            if (isLoading != null && isLoading) {
                progressBar.setVisibility(View.VISIBLE);
            } else {
                progressBar.setVisibility(View.GONE);
            }
        });

        // 🔥 Load data from API
        viewModel.loadPosts(userId);

        viewModel.getError().observe(this, message -> {
            if (message != null) {
                Toast.makeText(this, message, Toast.LENGTH_LONG).show();
            }
        });


    }
}