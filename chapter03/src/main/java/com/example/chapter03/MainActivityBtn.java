package com.example.chapter03;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.chapter03.utls.DateUtils;

public class MainActivityBtn extends AppCompatActivity {

    private TextView textView;

    //初始化情况，注意生命周期
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main_btn);
        textView = findViewById(R.id.tv_result); //只会执行1次
    }

    public void doClick(View view) {
        String desc = String.format("%s you click button: %s", DateUtils.getNowTime(),((Button)view).getText());
        textView.setText(desc);
    }
}