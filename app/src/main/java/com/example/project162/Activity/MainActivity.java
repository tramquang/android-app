package com.example.project162.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project162.Adapter.*;
import com.example.project162.Database.DatabaseHelper;
import com.example.project162.Model.*;
import com.example.project162.R;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Category> categoryList;
    private List<Foods> foodsList;
    private RecyclerView recyclerView;
    private RecyclerView recyclerViewBestFood;
    private CategoryAdapter categoryAdapter;
    private DatabaseHelper dbHelper;
    private ImageView cartBtn,logoutBtn;
    private TextView textView10;
    public UserManager userManager;
    public CartManager cartManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        dbHelper = new DatabaseHelper(this);
        userManager = UserManager.getInstance();
        cartManager = CartManager.getInstance();

        categoryList = dbHelper.getAllCategories();
        textView10 = findViewById(R.id.textView10);
        logoutBtn = findViewById(R.id.logoutBtn);
        recyclerView = findViewById(R.id.categoryView);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        categoryAdapter = new CategoryAdapter(this, categoryList);
        recyclerView.setAdapter(categoryAdapter);
        ///////////////

        foodsList = dbHelper.getAllFoods();
        recyclerViewBestFood = findViewById(R.id.bestFoodView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerViewBestFood.setLayoutManager(layoutManager);
        BestFoodsAdapter bestFoodsAdapter = new BestFoodsAdapter(this,foodsList);
        recyclerViewBestFood.setAdapter(bestFoodsAdapter);
        cartBtn = findViewById(R.id.cartBtn);
        /////
        textView10.setText(userManager.getCurrentUser().getUserName());
        cartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CartActivity.class);
                startActivity(intent);

            }
        });
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userManager.resetInstance();
                cartManager.resetInstance();
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);

            }
        });
        Spinner priceSp = findViewById(R.id.priceSp);
        ArrayAdapter<CharSequence> priceAdapter  = ArrayAdapter.createFromResource(this,
                R.array.price_ranges, android.R.layout.simple_spinner_item);

        // Specify the layout to use when the list of choices appears
        priceAdapter .setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Apply the adapter to the spinner
        priceSp.setAdapter(priceAdapter);
        /////
        Spinner timeSp = findViewById(R.id.timeSp);
        ArrayAdapter<CharSequence> timeAdapter = ArrayAdapter.createFromResource(this,
                R.array.time_ranges, android.R.layout.simple_spinner_item);
        timeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        timeSp.setAdapter(timeAdapter);
        Spinner addressSp = findViewById(R.id.locationSp);
        ArrayAdapter<CharSequence> addressAdapter = ArrayAdapter.createFromResource(this,
                R.array.address_ranges, android.R.layout.simple_spinner_item);
        addressAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        addressSp.setAdapter(addressAdapter);


    }
}