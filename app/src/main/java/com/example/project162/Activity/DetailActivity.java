package com.example.project162.Activity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.example.project162.Model.*;
import com.bumptech.glide.Glide;
import com.example.project162.R;
import android.view.View;
import android.widget.Toast;

public class DetailActivity extends AppCompatActivity {
    private ImageView pic;
    private TextView titleTxt, priceTxt, descriptionTxt, timeTxt,
            rateTxt, numTxt , minusBtn ,plusBtn ,totalTxt;
    private RatingBar ratingBar;
    private AppCompatButton addBtn;
    private ImageView backBtn;
    private Foods food;
    public CartManager cartManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        ///
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        //
        cartManager = CartManager.getInstance();
        ////
        pic = findViewById(R.id.pic);
        titleTxt = findViewById(R.id.titleTxt);
        priceTxt = findViewById(R.id.priceTxt);
        descriptionTxt = findViewById(R.id.descriptionTxt);
        timeTxt = findViewById(R.id.timeTxt);
        rateTxt = findViewById(R.id.rateTxt);
        numTxt = findViewById(R.id.numTxt);
        ratingBar = findViewById(R.id.ratingBar);
        minusBtn = findViewById(R.id.minusBtn);
        plusBtn = findViewById(R.id.plusBtn);
        totalTxt = findViewById(R.id.totalTxt);
        addBtn = findViewById(R.id.addBtn);
        backBtn = findViewById(R.id.backBtn);
        ///////
        food = (Foods) getIntent().getSerializableExtra("food");
        if (food != null) {
            titleTxt.setText(food.getTitle());
            priceTxt.setText("$" + food.getPrice());
            descriptionTxt.setText("Your food description here");  // Bạn có thể thêm mô tả chi tiết ở đây nếu có
            rateTxt.setText( " Rating");
            ratingBar.setRating((float) food.getLocationId());
            totalTxt.setText(food.getPrice()+"");
            // Sử dụng Glide để load hình ảnh từ đường dẫn
            String imageName = food.getImagePath();
            int drawableResourceId = getResources().getIdentifier(imageName, "drawable", getPackageName());

            // Sử dụng Glide để tải và hiển thị hình ảnh
            Glide.with(this)
                    .load(drawableResourceId)
                    .into(pic);
        }

        ////
        minusBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentNum = Integer.parseInt(numTxt.getText().toString());
                if (currentNum > 1) { // Đảm bảo giá trị không nhỏ hơn 1

                    numTxt.setText(String.valueOf(currentNum - 1));
                    totalTxt.setText((currentNum - 1)*food.getPrice()+"");
                }
            }
        });

        // Thiết lập OnClickListener cho plusBtn
        plusBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentNum = Integer.parseInt(numTxt.getText().toString());
                numTxt.setText(String.valueOf(currentNum + 1));
                totalTxt.setText((currentNum + 1)*food.getPrice()+"");

            }
        });
        ////
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DetailActivity.this, "Item added to cart", Toast.LENGTH_LONG ).show();
                int currentNum = Integer.parseInt(numTxt.getText().toString());
                cartManager.addOrUpdateCartItem(food,currentNum);

            }
        });
        backBtn.setOnClickListener(v -> {
            finish();
        });


    }
}