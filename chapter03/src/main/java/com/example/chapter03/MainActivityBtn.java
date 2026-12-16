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

//自己的activity继承 View.OnClickListener , 然后通过ID进行不同的事件监听回调
public class MainActivityBtn extends AppCompatActivity implements View.OnClickListener {

    private TextView textView;

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn) {
            String desc = String.format("%s you click button: %s", DateUtils.getNowTime(),((Button)v).getText());
            textView.setText(desc);
        }
    }

    //初始化情况，注意生命周期
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main_btn);
        textView = findViewById(R.id.tv_result);
        Button btn = findViewById(R.id.btn);
        btn.setOnClickListener(this); //绑定事件，全局继承写法
    }
}