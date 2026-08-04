package com.example.testgpt.ui.level1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import com.example.testgpt.R;
import com.example.testgpt.data.PostInterface;
import com.example.testgpt.data.PostsClient;
import com.example.testgpt.databinding.ActivityMainLevel1Binding;
import com.example.testgpt.model.PostModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.example.testgpt.ui.PostsActivity;
import com.example.testgpt.ui.level2.MainActivity_Level2;


public class MainActivity_Level1 extends AppCompatActivity {

    private Level1ViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_level1);
        ActivityMainLevel1Binding binding =
                DataBindingUtil.setContentView(this, R.layout.activity_main_level1);
        viewModel = new ViewModelProvider(this).get(Level1ViewModel.class);
        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(this);

        TextView txtScore = findViewById(R.id.txtScore);
        Button btnNext = findViewById(R.id.btnNext);
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity_Level1.this, MainActivity_Level2.class);
            startActivity(intent);
        });

        binding.btnGoPosts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity_Level1.this, PostsActivity.class);
            intent.putExtra("USER_ID", 1);
            startActivity(intent);
        });

        Button btn = findViewById(R.id.btnScore);
        /*btn.setOnClickListener(v -> {
            viewModel.increaseScore();
        });*/

        /*viewModel.getScore().observe(this, score -> {
            txtScore.setText("Score: " + score);
        });*/

        btn.setOnClickListener(v -> {
            viewModel.increaseScore();
        });



        // 🔥 Direct API call inside Activity (BAD practice, but for learning)

        PostInterface api = PostsClient
                .getRetrofit()
                .create(PostInterface.class);

        Call<List<PostModel>> call = api.getPosts();

        call.enqueue(new Callback<List<PostModel>>() {
            @Override
            public void onResponse(Call<List<PostModel>> call, Response<List<PostModel>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    List<PostModel> posts = response.body();

                    for (PostModel post : posts) {
                        Log.d("LEVEL1_TITLE", post.getTitle());
                    }

                } else {
                    Log.e("LEVEL1_ERROR", "Response failed");
                }
            }

            @Override
            public void onFailure(Call<List<PostModel>> call, Throwable t) {
                Log.e("LEVEL1_ERROR", t.getMessage());
            }
        });
    }

}