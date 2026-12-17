package com.example.chapter03;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityForbidBtn extends AppCompatActivity implements View.OnClickListener{

    private Button btn3;

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_forbid_btn);
        Button btn1 = findViewById(R.id.btn_1);
        Button btn2 = findViewById(R.id.btn_2);
        btn3 = findViewById(R.id.btn_3);
        textView = findViewById(R.id.text_1);

        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn_1) {
            //启用当前空间
            btn3.setEnabled(true);
            btn3.setTextColor(Color.BLACK);
        } else if (id == R.id.btn_2) {
            btn3.setEnabled(false);
            btn3.setTextColor(Color.GRAY);
        } else if (id == R.id.btn_3) {
            String desc = "click hello";
            textView.setText(desc);
        }
    }
}