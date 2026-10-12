package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * 任务5：使用 RecyclerView、Adapter 与 ViewHolder 实现列表视图
 * 列表项包含图片、名称；单击显示名称；点击按钮增加一条记录后列表立即更新
 */
public class RecyclerViewActivity extends AppCompatActivity {

    /** 列表项数据模型 */
    public static class Animal {
        public final String name;
        public final int image;

        public Animal(String name, int image) {
            this.name = name;
            this.image = image;
        }
    }

    private final List<Animal> animals = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        String[] names = {getString(R.string.animal_lion), getString(R.string.animal_tiger),
                getString(R.string.animal_monkey), getString(R.string.animal_dog),
                getString(R.string.animal_cat), getString(R.string.animal_elephant)};
        int[] images = {R.drawable.lion, R.drawable.tiger, R.drawable.monkey,
                R.drawable.dog, R.drawable.cat, R.drawable.elephant};
        for (int i = 0; i < names.length; i++) {
            animals.add(new Animal(names[i], images[i]));
        }

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        AnimalAdapter adapter = new AnimalAdapter();
        recyclerView.setAdapter(adapter);

        // 增加一条记录，列表立即更新
        findViewById(R.id.btn_add).setOnClickListener(v -> {
            int index = animals.size();
            animals.add(new Animal(names[index % names.length] + (index / names.length),
                    images[index % images.length]));
            adapter.notifyItemInserted(animals.size() - 1);
            recyclerView.scrollToPosition(animals.size() - 1);
        });
    }

    private class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

        class ViewHolder extends RecyclerView.ViewHolder {
            final TextView tvName;
            final ImageView ivImage;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_name);
                ivImage = itemView.findViewById(R.id.iv_image);
            }
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_animal, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Animal animal = animals.get(position);
            holder.tvName.setText(animal.name);
            holder.ivImage.setImageResource(animal.image);
            // 单击列表项显示名称
            holder.itemView.setOnClickListener(v ->
                    Toast.makeText(RecyclerViewActivity.this, animal.name, Toast.LENGTH_SHORT).show());
        }

        @Override
        public int getItemCount() {
            return animals.size();
        }
    }
}
