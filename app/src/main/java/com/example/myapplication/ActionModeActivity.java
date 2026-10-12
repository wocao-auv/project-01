package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 任务4：上下文操作模式（ActionMode）的上下文菜单
 * 长按列表项进入 ActionMode，顶部显示"1 selected"和删除按钮，选中项高亮
 */
public class ActionModeActivity extends AppCompatActivity {

    private ActionMode actionMode;
    private int selectedPosition = -1;
    private View selectedView;
    private List<Map<String, Object>> data;
    private SimpleAdapter adapter;

    private final ActionMode.Callback callback = new ActionMode.Callback() {
        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            mode.getMenuInflater().inflate(R.menu.menu_action_mode, menu);
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return false;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            if (item.getItemId() == R.id.action_delete) {
                data.remove(selectedPosition);
                adapter.notifyDataSetChanged();
                mode.finish();
                return true;
            }
            return false;
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            if (selectedView != null) {
                selectedView.setBackgroundColor(Color.TRANSPARENT);
                selectedView = null;
            }
            selectedPosition = -1;
            actionMode = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_mode);

        String[] names = {"One", "Two", "Three", "Four", "Five"};
        data = new ArrayList<>();
        for (String name : names) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", name);
            item.put("image", R.mipmap.ic_launcher);
            data.add(item);
        }
        adapter = new SimpleAdapter(this, data, R.layout.item_droid,
                new String[]{"name", "image"},
                new int[]{R.id.tv_name, R.id.iv_icon});
        ListView listView = findViewById(R.id.list_view);
        listView.setAdapter(adapter);

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            if (actionMode != null) {
                return false;
            }
            selectedPosition = position;
            selectedView = view;
            view.setBackgroundColor(0xFF33B5E5);
            actionMode = startSupportActionMode(callback);
            if (actionMode != null) {
                actionMode.setTitle((position + 1) + " selected");
            }
            return true;
        });
    }
}
