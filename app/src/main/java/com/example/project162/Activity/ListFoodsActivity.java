package com.example.project162.Activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project162.Adapter.BestFoodsAdapter;
import com.example.project162.Adapter.FoodsAdapter;
import com.example.project162.Database.DatabaseHelper;
import com.example.project162.Model.Foods;
import com.example.project162.R;

import java.util.List;

public class ListFoodsActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private List<Foods> foodsList;
    private RecyclerView recyclerViewBestFood;
    private ImageView backBtn;
    private TextView titleTxt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_foods);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        titleTxt = findViewById(R.id.titleTxt);
        backBtn = findViewById(R.id.backBtn);
        int id = (int)getIntent().getSerializableExtra("id");

        backBtn.setOnClickListener(v -> {
            finish();
        });
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        dbHelper = new DatabaseHelper(this);
        foodsList = dbHelper.getFoodsByCategoryId(id);
        recyclerViewBestFood = findViewById(R.id.foodListView);
        recyclerViewBestFood.setLayoutManager(layoutManager);
        FoodsAdapter bestFoodsAdapter = new FoodsAdapter(this,foodsList);
        recyclerViewBestFood.setAdapter(bestFoodsAdapter);
        titleTxt.setText(foodsList.get(1).getTitle());
    }
}