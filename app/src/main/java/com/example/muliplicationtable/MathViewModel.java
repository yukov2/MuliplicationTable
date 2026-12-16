package com.example.muliplicationtable;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MathViewModel extends ViewModel {
    Model model;
    private MutableLiveData<Integer> num1 = new MutableLiveData<>();
    private MutableLiveData<Integer> num2 = new MutableLiveData<>();
    private MutableLiveData<Boolean> answerCorrect = new MutableLiveData<>();


    public LiveData<Integer> getNum1() {
        return num1;
    }
    public LiveData<Integer> getNum2() {
        return num2;
    }

    public LiveData<Boolean> getAnswerCorrect() {
        return answerCorrect;
    }

    public void newQuestion() {


        model.newRandomNums();


        num1.setValue(model.getNum1());
        num2.setValue(model.getNum2());


        answerCorrect.setValue(null);
    }



    public void setGamemode(Gamemode gamemode) {
        switch (gamemode) {
            case KEFEL:
                model = new KefelModel();
                newQuestion();
                break;
            case CHALLENGE:
                model = new ChallengeModel();
                newQuestion();
                break;
            case UP_TO_20:
                model = new Upto20Model();
                newQuestion();
                break;
        }



    }

    public void checkAnswer(int ans) {
        boolean correct = model.checkAnswer(ans);
        answerCorrect.setValue(correct);

        if (correct) {
            newQuestion();
        }
    }







}
