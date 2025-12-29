package com.example.project162.Adapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.project162.Activity.DetailActivity;
import com.example.project162.Activity.ListFoodsActivity;
import com.example.project162.R;
import com.example.project162.Model.*;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>{
List<Category> items;
Context context;
public CategoryAdapter(Context context, List<Category> items) {
    this.context = context;
    this.items = items;
}


    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        Category category = items.get(position);
        holder.catNameTxt.setText(category.getName());
        switch (position) {
            case 0: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_0_background);
                break;
            }
            case 1: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_1_background);
                break;
            }
            case 2: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_2_background);
                break;
            }
            case 3: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_3_background);
                break;
            }
            case 4: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_4_background);
                break;
            }
            case 5: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_5_background);
                break;
            }
            case 6: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_6_background);
                break;
            }
            case 7: {
                holder.imgCat.setBackgroundResource(R.drawable.cat_7_background);
                break;
            }
        }
        // Lấy tên hình ảnh từ dữ liệu biến nầy thay đổi
        String imagePath = category.getImagePath();

// Lấy ID của resource drawable từ tên của nó
        int drawableResourceId = context.getResources().getIdentifier(imagePath,
                "drawable", holder.itemView.getContext().getPackageName());

// Sử dụng Glide để tải và hiển thị hình ảnh
        Glide.with(context)
                .load(drawableResourceId)
                .into(holder.imgCat);
        holder.constraintLayoutCategory.setOnClickListener(v -> {
            Intent intent = new Intent(this.context, ListFoodsActivity.class);
            intent.putExtra("id",category.getId());
            this.context.startActivity(intent);
        });


    }

    @Override
    public int getItemCount() {
        return items.size();
    }
public static class CategoryViewHolder extends RecyclerView.ViewHolder {

    TextView catNameTxt;
    ImageView imgCat;
    private ConstraintLayout constraintLayoutCategory;
    @SuppressLint("WrongViewCast")
    public CategoryViewHolder(@NonNull View itemView) {
        super(itemView);

        catNameTxt = itemView.findViewById(R.id.catNameTxt);
        imgCat = itemView.findViewById(R.id.imgCat);
        constraintLayoutCategory = itemView.findViewById(R.id.constraintLayoutCategory);

    }
}
}
