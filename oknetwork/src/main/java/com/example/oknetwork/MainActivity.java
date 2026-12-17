package com.example.oknetwork;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import utils.Utils;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    OkHttpClient okHttpClient;
    private TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        findViewById(R.id.btn_http).setOnClickListener(this);
        textView = findViewById(R.id.tv_result);

        //okHttpClient = new OkHttpClient();
        okHttpClient = new OkHttpClient.Builder().build(); //单例
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_http) {
            testGet();
        }
    }

    private void testGet() {

        //这是表单，需要json
        FormBody formBody = new FormBody.Builder()
                .add("test","trr")
                .build();

        RequestBody requestBody = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), "\"request\"");


        Request request = new Request.Builder()
                // 需先执行 adb reverse tcp:8002 tcp:8002，把模拟器端口转发到宿主机
                //.url("http://localhost:8002/site/test") -->get
                .url("http://localhost:8002/site/test-game-send")
               // .post(formBody)
                .post(requestBody)
                .build();
        //同步
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    Response response = okHttpClient.newCall(request).execute();
//
//                    String result = response.body().string();
//                    runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            textView.setText(result);
//                        }
//                    });
//
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            }
//        }).start();
        //异步处理
        okHttpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {

            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String result = response.body().string();
                //只能在主线程更新UI
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        textView.setText(result);
                    }
                });
            }
        });
    }
}