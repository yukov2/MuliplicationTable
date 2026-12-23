package com.example.muliplicationtable;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {
    MathViewModel viewModel;
    Button btnChallenge;
    Button btnUpto20;
    Button btnKefel;
    Button btnCheckAns;
    EditText ans;
    TextView tvNum1;
    TextView tvNum2;
    TextView tvUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnChallenge = findViewById(R.id.btnChallenge);
        btnKefel = findViewById(R.id.btnKefel);
        btnUpto20 = findViewById(R.id.btnUpto20);
        btnCheckAns = findViewById(R.id.btnCheckans);
        ans = findViewById(R.id.answerBox);
        tvNum1 = findViewById(R.id.tvNum1);
        tvNum2 = findViewById(R.id.tvNum2);
        tvUsername = findViewById(R.id.tvUserName);
        viewModel = new ViewModelProvider(this).get(MathViewModel.class);

        Intent intent = getIntent();
        tvUsername.setText(intent.getStringExtra("firstName") +" " + intent.getStringExtra("lastName"));



        viewModel.getNum1().observe(this, number -> {
            tvNum1.setText(String.valueOf(number));
        });

        viewModel.getNum2().observe(this, number -> {
            tvNum2.setText(String.valueOf(number));
        });


        viewModel.getAnswerCorrect().observe(this, correct -> {
            if (correct == null) {
                return;
            }

            if (correct) {
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
                ans.setText("");
            }
            else {
                Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
                ans.setText("");
            }
        });




        btnUpto20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                viewModel.setGamemode(Gamemode.UP_TO_20);
            }
        });
        btnKefel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.setGamemode(Gamemode.KEFEL);
            }
        });

        btnChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                viewModel.setGamemode(Gamemode.CHALLENGE);

            }
        });

        btnCheckAns.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String answer = ans.getText().toString();
                viewModel.checkAnswer(Integer.parseInt(answer));
            }
        });


    }


}