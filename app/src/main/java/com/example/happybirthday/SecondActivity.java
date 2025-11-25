package com.example.happybirthday;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textGreeting, textAge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textGreeting = findViewById(R.id.textGreeting);
        textAge = findViewById(R.id.textAge);

        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);

        textGreeting.setText("С днем рождения, " + name + "!");
        textAge.setText("Возраст: " + age);
    }
}
