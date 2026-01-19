package com.example.pz13;


import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    public boolean Started = false;
    public boolean Finished = false;


    private final Handler handler = new Handler();
    private Runnable boatDriveRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Objects.requireNonNull(this.getSupportActionBar()).hide();
        } catch (NullPointerException ignored) {}

        setContentView(R.layout.activity_main);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        boatDriveRunnable = new Runnable() {
            @Override
            public void run() {
                if (Started && !Finished) {
                    autoDriveCar2();

                    handler.postDelayed(this, 200);
                }
            }
        };
    }

    public void Start(View view) {
        ImageButton button = findViewById(R.id.btnStart);

        if (!Finished) {
            if (!Started) {
                button.setBackgroundColor(Color.RED);
                Started = true;

                handler.post(boatDriveRunnable);
            } else {
                button.setBackgroundColor(Color.GREEN);
                Started = false;

                handler.removeCallbacks(boatDriveRunnable);
            }
        } else {
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            startActivity(intent);
        }
    }


    public void Drive1(View view) {
        if (Started && !Finished) {
            moveCar(findViewById(R.id.Car1), "Вы победили!");
        }
    }


    public void Drive2(View view) {

    }


    private void autoDriveCar2() {
        moveCar(findViewById(R.id.Car2), "Бот победил!");
    }


    private void moveCar(View car, String winMessage) {
        TextView result = findViewById(R.id.tvResult);
        ImageButton startBtn = findViewById(R.id.btnStart);

        ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) car.getLayoutParams();
        margin.leftMargin += 10;
        margin.rightMargin -= 10;
        car.requestLayout();


        if (margin.rightMargin <= -1000) {
            Finished = true;
            Started = false;
            result.setText(winMessage);
            startBtn.setBackgroundColor(Color.YELLOW);
            handler.removeCallbacks(boatDriveRunnable);
        }
    }
}