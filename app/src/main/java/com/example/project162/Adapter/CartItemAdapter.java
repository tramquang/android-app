package com.example.project162.Adapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.project162.R;
import com.example.project162.Model.*;
import java.util.List;

public class CartItemAdapter extends RecyclerView.Adapter<CartItemAdapter.CartItemViewHolder> {

    private List<CartItem> cartItems;
    private Context context;
    /// moi them
    private OnCartItemClickListener listener;


    public interface OnCartItemClickListener {
        void onMinusClick(int position);
        void onPlusClick(int position);
    }
    public CartItemAdapter(Context context, List<CartItem> cartItems,OnCartItemClickListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_cart, parent, false);
        return new CartItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartItemViewHolder holder, int position) {
        CartItem cartItem = cartItems.get(position);
        Foods food = cartItem.getFood();
        holder.titleTxt.setText(food.getTitle());
        holder.totalEachItem.setText("$" + food.getPrice());
        holder.feeEachItem.setText("$" + food.getPrice()*cartItem.getQuantity());
        holder.numberItemTxt.setText(cartItem.getQuantity()+"");
        // Sử dụng Glide để load hình ảnh từ đường dẫn
        String imageName = food.getImagePath();
        int drawableResourceId = context.getResources().getIdentifier(imageName,
                "drawable", holder.itemView.getContext().getPackageName());

        // Sử dụng Glide để tải và hiển thị hình ảnh
        Glide.with(context)
                .load(drawableResourceId)
                .into(holder.pic);


        // Các thông tin khác của món ăn bạn muốn hiển thị
//        holder.minusCartBtn.setOnClickListener(v -> {
//            int currentNum = Integer.parseInt(holder.numberItemTxt.getText().toString());
//            if (currentNum > 1) { // Đảm bảo giá trị không nhỏ hơn 1
//
//                holder.numberItemTxt.setText(String.valueOf(currentNum - 1));
//                //totalTxt.setText((currentNum - 1)*food.getPrice()+"");
//            }
//        });
//        holder.plusCartBtn.setOnClickListener(v -> {
//
//        });
        holder.minusCartBtn.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMinusClick(position);
            }
        });
        holder.plusCartBtn.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPlusClick(position);
            }
        });


        // Xử lý sự kiện khi cần
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public class CartItemViewHolder extends RecyclerView.ViewHolder {
        ImageView pic;
        TextView titleTxt, totalEachItem, feeEachItem, numberItemTxt, minusCartBtn, plusCartBtn;

        public CartItemViewHolder(@NonNull View itemView) {
            super(itemView);

            pic = itemView.findViewById(R.id.pic);
            titleTxt = itemView.findViewById(R.id.titleTxt);
            totalEachItem = itemView.findViewById(R.id.totalEachItem);
            feeEachItem = itemView.findViewById(R.id.feeEachItem);
            numberItemTxt = itemView.findViewById(R.id.numberItemTxt);
            minusCartBtn = itemView.findViewById(R.id.minusCartBtn);
            plusCartBtn = itemView.findViewById(R.id.plusCartBtn);
        }
    }
}
