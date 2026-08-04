package com.example.testgpt.ui.level1;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.testgpt.data.ScoreRepository;

public class Level1ViewModel extends ViewModel {

    //public MutableLiveData<Integer> score = new MutableLiveData<>(0);
    public MutableLiveData<Integer> score = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private ScoreRepository repository = new ScoreRepository();
    public Level1ViewModel() {
        score.setValue(repository.getScore());
    }

    public MutableLiveData<Integer> getScore() {
        return score;
    }


    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    /*public void increaseScore() {
        int newScore = repository.increaseScore();
        score.setValue(newScore);
    }*/
    public void increaseScore() {

        isLoading.setValue(true);

        repository.increaseScoreAsync(new ScoreRepository.Callback() {
            @Override
            public void onResult(int newScore) {
                score.setValue(newScore);
                isLoading.setValue(false);
            }
        });
    }
}