package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 任务3：使用 XML 定义菜单
 * 字体大小（小10号/中16号/大20号）、普通菜单项（Toast）、字体颜色（红色/黑色）
 */
public class MenuActivity extends AppCompatActivity {

    private TextView tvTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        tvTest = findViewById(R.id.tv_test);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_test, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.font_small) {
            tvTest.setTextSize(10);   // 10号字
            return true;
        } else if (id == R.id.font_medium) {
            tvTest.setTextSize(16);   // 16号字
            return true;
        } else if (id == R.id.font_large) {
            tvTest.setTextSize(20);   // 20号字
            return true;
        } else if (id == R.id.menu_normal) {
            Toast.makeText(this, getString(R.string.normal_item_clicked), Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.color_red) {
            tvTest.setTextColor(Color.RED);
            return true;
        } else if (id == R.id.color_black) {
            tvTest.setTextColor(Color.BLACK);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
