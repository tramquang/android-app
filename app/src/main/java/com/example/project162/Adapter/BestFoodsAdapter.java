package com.example.project162.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.bumptech.glide.Glide;
import com.example.project162.Activity.DetailActivity;
import com.example.project162.R;
import com.example.project162.Model.*;

import java.util.List;

;

public class BestFoodsAdapter extends RecyclerView.Adapter<BestFoodsAdapter.FoodsViewHolder> {
    private List<Foods> foodsList;
    private Context context;

    public BestFoodsAdapter(Context context, List<Foods> foodsList) {
        this.foodsList = foodsList;
        this.context = context;
    }

    @NonNull
    @Override
    public FoodsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_best_deal, parent, false);
        return new FoodsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodsViewHolder holder, int position) {
        Foods food = foodsList.get(position);
        holder.titleTxt.setText(food.getTitle());
        holder.starTxt.setText(String.valueOf(food.getStar()));
        holder.timeTxt.setText(String.valueOf(food.getTimeValue()));
        holder.priceTxt.setText("$" + food.getPrice());
        // Sử dụng Glide hoặc Picasso để load hình ảnh từ đường dẫn
        // Sử dụng Glide hoặc Picasso để load hình ảnh từ đường dẫn
        String imageName = food.getImagePath();
        int drawableResourceId = context.getResources().getIdentifier(imageName,
                "drawable", holder.itemView.getContext().getPackageName());

        // Sử dụng Glide để tải và hiển thị hình ảnh
        Glide.with(context)
                .load(drawableResourceId)
                .into(holder.pic);

        // Thêm sự kiện click vào button "Mua hàng"
        holder.FrameLayoutBestDeal.setOnClickListener(v -> {
            Intent intent = new Intent(this.context, DetailActivity.class);
            intent.putExtra("food", food);
            this.context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return foodsList.size();
    }

    public class FoodsViewHolder extends RecyclerView.ViewHolder {
        ImageView pic;
        TextView titleTxt, starTxt, timeTxt, priceTxt;
        TextView textView15;
        FrameLayout FrameLayoutBestDeal;

        public FoodsViewHolder(@NonNull View itemView) {
            super(itemView);
            pic = itemView.findViewById(R.id.pic);
            titleTxt = itemView.findViewById(R.id.titleTxt);
            starTxt = itemView.findViewById(R.id.starTxt);
            timeTxt = itemView.findViewById(R.id.timeTxt);
            priceTxt = itemView.findViewById(R.id.priceTxt);
            textView15 = itemView.findViewById(R.id.textView15);
            FrameLayoutBestDeal = itemView.findViewById(R.id.FrameLayoutBestDeal);
        }
    }
}

