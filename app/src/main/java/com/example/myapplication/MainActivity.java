package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/** 实验二入口：分别展示线性、表格、约束布局及 Compose 界面。 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_linear).setOnClickListener(v ->
                startActivity(new Intent(this, LinearLayoutActivity.class)));
        findViewById(R.id.btn_table).setOnClickListener(v ->
                startActivity(new Intent(this, TableLayoutActivity.class)));
        findViewById(R.id.btn_constraint_calculator).setOnClickListener(v ->
                startActivity(new Intent(this, ConstraintCalculatorActivity.class)));
        findViewById(R.id.btn_constraint_space).setOnClickListener(v ->
                startActivity(new Intent(this, ConstraintSpaceActivity.class)));
        findViewById(R.id.btn_compose).setOnClickListener(v ->
                startActivity(new Intent(this, ComposeTaskActivity.class)));
    }
}
