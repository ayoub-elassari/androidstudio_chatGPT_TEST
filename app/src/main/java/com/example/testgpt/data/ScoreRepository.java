package com.example.testgpt.data;


import android.os.Handler;
import android.os.Looper;

public class ScoreRepository {
    private int score = 0;

    public int getScore() {
        return score;
    }

    public int increaseScore() {
        score++;
        return score;
    }



    // NEW: simulate API call
    public void increaseScoreAsync(Callback callback) {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            score++;
            callback.onResult(score);
        }, 2000); // 2 seconds delay
    }

    // Callback interface
    public interface Callback {
        void onResult(int newScore);
    }
}