package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 实验三主入口：五个按钮分别进入五个实验任务
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_list_view).setOnClickListener(v ->
                startActivity(new Intent(this, ListViewActivity.class)));
        findViewById(R.id.btn_alert_dialog).setOnClickListener(v ->
                startActivity(new Intent(this, DialogActivity.class)));
        findViewById(R.id.btn_xml_menu).setOnClickListener(v ->
                startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.btn_action_mode).setOnClickListener(v ->
                startActivity(new Intent(this, ActionModeActivity.class)));
        findViewById(R.id.btn_recycler_view).setOnClickListener(v ->
                startActivity(new Intent(this, RecyclerViewActivity.class)));
    }
}
