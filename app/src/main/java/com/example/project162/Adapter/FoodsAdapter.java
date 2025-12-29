package com.example.project162.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.bumptech.glide.Glide;
import com.example.project162.Activity.DetailActivity;
import com.example.project162.R;
import com.example.project162.Model.*;
public class FoodsAdapter extends RecyclerView.Adapter<FoodsAdapter.FoodsViewHolder> {

    private Context context;
    private List<Foods> foodsList;
    private CartManager cartManager;
    public FoodsAdapter(Context context, List<Foods> foodsList) {
        this.context = context;
        this.foodsList = foodsList;
    }

    @NonNull
    @Override
    public FoodsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.viewholder_list_food, parent, false);
        return new FoodsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodsViewHolder holder, int position) {
        Foods food = foodsList.get(position);
        holder.titleTxt.setText(food.getTitle());
        holder.timeTxt.setText(food.getTimeValue() + " min");
        holder.priceTxt.setText("$" + food.getPrice());
        holder.rateTxt.setText("" + food.getStar());
        String imageName = food.getImagePath();
        // Sử dụng Glide hoặc Picasso để load hình ảnh từ đường dẫn
        int drawableResourceId = context.getResources().getIdentifier(imageName,
                "drawable", holder.itemView.getContext().getPackageName());

        // Sử dụng Glide để tải và hiển thị hình ảnh
        Glide.with(context)
                .load(drawableResourceId)
                .into(holder.pic);

        // Thêm sự kiện click vào button "Mua hàng"
        holder.cardViewFoods.setOnClickListener(v -> {
            Intent intent = new Intent(this.context, DetailActivity.class);
            intent.putExtra("food", food);
            this.context.startActivity(intent);
        });

    }


    @Override
    public int getItemCount() {
        return foodsList.size();
    }

    public static class FoodsViewHolder extends RecyclerView.ViewHolder {
        TextView titleTxt, priceTxt, rateTxt, timeTxt;
        ImageView pic;
        CardView cardViewFoods;
        public FoodsViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTxt = itemView.findViewById(R.id.titleTxt);
            priceTxt = itemView.findViewById(R.id.priceTxt);
            rateTxt = itemView.findViewById(R.id.rateTxt);
            timeTxt = itemView.findViewById(R.id.timeTxt);
            pic = itemView.findViewById(R.id.img);
            cardViewFoods = itemView.findViewById(R.id.cardViewFoods);

    }
}
}
