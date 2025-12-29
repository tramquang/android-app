package com.example.project162.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project162.Database.DatabaseHelper;
import com.example.project162.Model.*;
import com.example.project162.Adapter.*;
import com.bumptech.glide.Glide;
import com.example.project162.R;

import java.util.List;

public class CartActivity extends AppCompatActivity implements CartItemAdapter.OnCartItemClickListener {
    public CartManager cartManager;
    public UserManager userManager;
    private RecyclerView recyclerView;
    private CartItemAdapter adapter;
    private ImageView backBtn;
    private DatabaseHelper databaseHelper;
    ////// moi them
    private TextView totalFeeTxt,deliveryTxt,taxTxt,totalTxt;

    private EditText editTextText;
    private AppCompatButton button,button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        // moi them
        totalFeeTxt = findViewById(R.id.totalFeeTxt);
        deliveryTxt = findViewById(R.id.deliveryTxt);
        taxTxt = findViewById(R.id.taxTxt);
        totalTxt = findViewById(R.id.totalTxt);
        editTextText = findViewById(R.id.editTextText);
        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        ///
        backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> {
            finish();
        });
        //////
        cartManager = CartManager.getInstance();
        List<CartItem> cartItems = cartManager.getCartItems();
        userManager = UserManager.getInstance();


        recyclerView = findViewById(R.id.cardView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new CartItemAdapter(this, cartItems,this);
        recyclerView.setAdapter(adapter);
        updateCartSummary();
        // Thiết lập sự kiện nhấn nút
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             //kiểm tra giỏ hàng
                if(cartItems.isEmpty()){
                    Toast.makeText(CartActivity.this, "\n" +
                            "Cart has no products", Toast.LENGTH_LONG ).show();
                }else {
                  int id = userManager.getCurrentUser().getId();
                    Order order = new Order(id);
                    databaseHelper = new DatabaseHelper(CartActivity.this);
                    databaseHelper.insertOrder(order);

                    //OrderDetail orderDetail = new OrderDetail();
                    for (CartItem cartItem : cartItems) {
                        // Lấy thông tin từ CartItem để tạo OrderDetail
                        Foods food = cartItem.getFood();
                        int quantity = cartItem.getQuantity();
                        double price = food.getPrice(); // Ví dụ lấy giá từ đối tượng Foods

                        // Tạo OrderDetail từ thông tin lấy được từ CartItem
                        OrderDetail orderDetail = new OrderDetail(id, food.getId(), quantity, price);
                        databaseHelper.insertOrderDetail(orderDetail);

                        // Thêm OrderDetail vào danh sách orderDetails
                    }
                    Toast.makeText(CartActivity.this, "\n" +
                            "Your order has been placed successfully", Toast.LENGTH_LONG ).show();
                    cartManager.clearCart();
                    adapter.notifyDataSetChanged();
                    Intent intent = new Intent(CartActivity.this, MainActivity.class);
                    startActivity(intent);
                }

            }});


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String discountCode = editTextText.getText().toString();
               if( isValidDiscountCode(discountCode)){
                String  totalString  = totalTxt.getText().toString();
                totalString = totalString.replaceAll("[^0-9]", "");
                int total;
                try {
                    total = Integer.parseInt(totalString);
                } catch (NumberFormatException e) {
                    // Xử lý lỗi nếu chuỗi không thể chuyển đổi sang số nguyên
                    total = 0; // Giá trị mặc định hoặc xử lý lỗi khác tùy theo yêu cầu của bạn
                }

                   totalTxt.setText("Discount applied: "+total*0.9+" $");
               }else{
                   Toast.makeText(CartActivity.this, "\n" +
                           "The discount code is incorrect, please re-enter", Toast.LENGTH_LONG ).show();
               }
            }
        });


    }



    @Override
    public void onMinusClick(int position) {
        //CartManager cartManager = CartManager.getInstance();
        List<CartItem> cartItems = cartManager.getCartItems();

        CartItem item = cartItems.get(position);
        if(item != null){
            if (item.getQuantity() > 0) {

           item.setQuantity(item.getQuantity() - 1);

           adapter.notifyItemChanged(position);
           updateCartSummary();
       }
        }


    }

    @Override
    public void onPlusClick(int position) {
        List<CartItem> cartItems = cartManager.getCartItems();

        CartItem item = cartItems.get(position);
        if(item != null){
            if (item.getQuantity() > -1) {

                item.setQuantity(item.getQuantity() + 1);

                adapter.notifyItemChanged(position);
                updateCartSummary();
            }
        }
    }
    // phương thức set lại
    private void updateCartSummary() {
        List<CartItem> cartItems = cartManager.getCartItems();
        // CartItem item = cartItems.get(position);
        // Cập nhật các TextView trong Activity hoặc Fragment với thông tin giỏ hàng mới
        int subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getQuantity() * item.getFood().getPrice();
        }

        totalFeeTxt.setText(subtotal+" $");
        // Giả sử phí giao hàng là cố định hoặc tính toán lại
        int deliveryFee = 10;
        deliveryTxt.setText(deliveryFee+" $");

        // Giả sử thuế là một phần trăm của tổng cộng
        int totalTax = (int) (subtotal * 0.1); // 10% thuế
        taxTxt.setText(totalTax+" $");
        int total = subtotal+deliveryFee+totalTax;
        totalTxt.setText(total+" $");
    }
    // Hàm kiểm tra mã giảm giá
    private boolean isValidDiscountCode(String discountCode) {
        // Ví dụ kiểm tra mã giảm giá hợp lệ
        return "12345".equals(discountCode);
    }




}