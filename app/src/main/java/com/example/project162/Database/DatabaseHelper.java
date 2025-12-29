package com.example.project162.Database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.project162.Model.*;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "mydatabase.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng foods
        String createFoodsTable = "CREATE TABLE foods (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "category_id INTEGER, " +
                "description TEXT, " +
                "best_food INTEGER, " + // SQLite không có kiểu boolean, sử dụng INTEGER 0 hoặc 1
                "location_id INTEGER, " +
                "price REAL, " +
                "image_path TEXT, " +
                "price_id INTEGER, " +
                "star REAL, " +
                "time_id INTEGER, " +
                "time_value INTEGER, " +
                "title TEXT, " +
                "number_in_cart INTEGER" +
                ");";
        db.execSQL(createFoodsTable);

        // Tạo bảng category
        String createCategoryTable = "CREATE TABLE category (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "image_path TEXT, " +
                "name TEXT" +
                ");";
        db.execSQL(createCategoryTable);

        // Tạo bảng user
        String createUserTable = "CREATE TABLE user (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT" +
                ");";
        db.execSQL(createUserTable);

        db.execSQL("CREATE TABLE orders ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "user_id INTEGER, "
                + "FOREIGN KEY(user_id) REFERENCES users(id));");
        db.execSQL("CREATE TABLE order_details ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "order_id INTEGER, "
                + "food_id INTEGER, "
                + "quantity INTEGER, "
                + "price REAL, "
                + "FOREIGN KEY(order_id) REFERENCES orders(id), "
                + "FOREIGN KEY(food_id) REFERENCES foods(id));");

    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Xử lý nâng cấp cơ sở dữ liệu nếu cần thiết
        db.execSQL("DROP TABLE IF EXISTS order_details");
        db.execSQL("DROP TABLE IF EXISTS orders");
        db.execSQL("DROP TABLE IF EXISTS foods");
        db.execSQL("DROP TABLE IF EXISTS category");
        db.execSQL("DROP TABLE IF EXISTS user");
        onCreate(db);
    }
    public long insertFood(Foods food) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category_id", food.getCategoryId());
        values.put("description", food.getDescription());
        values.put("best_food", food.isBestFood() ? 1 : 0);
        values.put("location_id", food.getLocationId());
        values.put("price", food.getPrice());
        values.put("image_path", food.getImagePath());
        values.put("price_id", food.getPriceId());
        values.put("star", food.getStar());
        values.put("time_id", food.getTimeId());
        values.put("time_value", food.getTimeValue());
        values.put("title", food.getTitle());
        values.put("number_in_cart", food.getNumberInCart());
        return db.insert("foods", null, values);
    }
    public long insertCategory(Category category) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("image_path", category.getImagePath());
        values.put("name", category.getName());
        return db.insert("category", null, values);
    }
    public long insertUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", user.getUserName());
        values.put("password", user.getPassWord());
        return db.insert("user", null, values);

    }
    public long insertOrderDetail(OrderDetail orderDetail) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("order_id", orderDetail.getOrderId());
        values.put("food_id", orderDetail.getFoodId());
        values.put("quantity", orderDetail.getQuantity());
        values.put("price", orderDetail.getPrice());
        long orderDetailId = db.insert("order_details", null, values);
        db.close();
        return orderDetailId;
    }
    public long insertOrder(Order order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", order.getUserId());
        long orderId = db.insert("orders", null, values);
        db.close();
        return orderId;
    }
    ////// các hàm get


    @SuppressLint("Range")
    public Foods getFoodById(int foodId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Foods food = null;
        Cursor cursor = db.rawQuery("SELECT * FROM Foods WHERE Id = ?", new String[] { String.valueOf(foodId) });

        if (cursor.moveToFirst()) {
            food = new Foods();
            food.setId(cursor.getInt(cursor.getColumnIndex("id")));
            food.setCategoryId(cursor.getInt(cursor.getColumnIndex("category_id")));
            food.setDescription(cursor.getString(cursor.getColumnIndex("description")));
            food.setBestFood(cursor.getInt(cursor.getColumnIndex("best_food")) == 1);
            food.setLocationId(cursor.getInt(cursor.getColumnIndex("location_id")));
            food.setPrice(cursor.getDouble(cursor.getColumnIndex("price")));
            food.setImagePath(cursor.getString(cursor.getColumnIndex("image_path")));
            food.setPriceId(cursor.getInt(cursor.getColumnIndex("price_id")));
            food.setStar(cursor.getDouble(cursor.getColumnIndex("star")));
            food.setTimeId(cursor.getInt(cursor.getColumnIndex("time_id")));
            food.setTimeValue(cursor.getInt(cursor.getColumnIndex("time_value")));
            food.setTitle(cursor.getString(cursor.getColumnIndex("title")));
            food.setNumberInCart(cursor.getInt(cursor.getColumnIndex("number_in_cart")));

        }

        cursor.close();
        return food;
    }

    @SuppressLint("Range")
    public List<Foods> getAllFoods() {
        List<Foods> foodsList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM foods", null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") Foods food = new Foods();
                food.setId(cursor.getInt(cursor.getColumnIndex("id")));
                food.setCategoryId(cursor.getInt(cursor.getColumnIndex("category_id")));
                food.setDescription(cursor.getString(cursor.getColumnIndex("description")));
                food.setBestFood(cursor.getInt(cursor.getColumnIndex("best_food")) == 1);
                food.setLocationId(cursor.getInt(cursor.getColumnIndex("location_id")));
                food.setPrice(cursor.getDouble(cursor.getColumnIndex("price")));
                food.setImagePath(cursor.getString(cursor.getColumnIndex("image_path")));
                food.setPriceId(cursor.getInt(cursor.getColumnIndex("price_id")));
                food.setStar(cursor.getDouble(cursor.getColumnIndex("star")));
                food.setTimeId(cursor.getInt(cursor.getColumnIndex("time_id")));
                food.setTimeValue(cursor.getInt(cursor.getColumnIndex("time_value")));
                food.setTitle(cursor.getString(cursor.getColumnIndex("title")));
                food.setNumberInCart(cursor.getInt(cursor.getColumnIndex("number_in_cart")));
                foodsList.add(food);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return foodsList;
    }
    // lấy foods đựa vào id
    @SuppressLint("Range")
    public List<Foods> getFoodsByCategoryId(int categoryId) {
        List<Foods> foodsList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM " + "foods" +
                " WHERE " +" category_id" + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(categoryId)});

        // Loop through all rows and add to list
        if (cursor.moveToFirst()) {
            do {
                Foods food = new Foods();
                food.setId(cursor.getInt(cursor.getColumnIndex("id")));
                food.setCategoryId(cursor.getInt(cursor.getColumnIndex("category_id")));
                food.setDescription(cursor.getString(cursor.getColumnIndex("description")));
                food.setBestFood(cursor.getInt(cursor.getColumnIndex("best_food")) == 1);
                food.setLocationId(cursor.getInt(cursor.getColumnIndex("location_id")));
                food.setPrice(cursor.getDouble(cursor.getColumnIndex("price")));
                food.setImagePath(cursor.getString(cursor.getColumnIndex("image_path")));
                food.setPriceId(cursor.getInt(cursor.getColumnIndex("price_id")));
                food.setStar(cursor.getDouble(cursor.getColumnIndex("star")));
                food.setTimeId(cursor.getInt(cursor.getColumnIndex("time_id")));
                food.setTimeValue(cursor.getInt(cursor.getColumnIndex("time_value")));
                food.setTitle(cursor.getString(cursor.getColumnIndex("title")));
                food.setNumberInCart(cursor.getInt(cursor.getColumnIndex("number_in_cart")));

                // Adding food to list
                foodsList.add(food);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return foodsList;
    }
    @SuppressLint("Range")
    /// lấy tất cả category
    public List<Category> getAllCategories() {
        List<Category> categoryList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectQuery = "SELECT * FROM category";
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndex("id"));
                String imagePath = cursor.getString(cursor.getColumnIndex("image_path"));
                String name = cursor.getString(cursor.getColumnIndex("name"));

                Category category = new Category(id, imagePath, name);
                categoryList.add(category);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return categoryList;
    }
    //// các hàm kiểm tra


    /// kiem tra user
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = null;
        Cursor cursor = null;
        boolean userExists = false;

        try {
            db = this.getReadableDatabase();
            String[] columns = { "id" };
            String selection = "username = ? AND password = ?";
            String[] selectionArgs = { username, password };

            cursor = db.query("user", columns, selection, selectionArgs, null, null, null);
            userExists = cursor.getCount() > 0;
        } catch (Exception e) {
            e.printStackTrace(); // Log lỗi nếu cần thiết
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }

        return userExists;
    }
    @SuppressLint("Range")
    public User getCheckUser(String username, String password) {
        SQLiteDatabase db = null;
        Cursor cursor = null;
        User user = null;

        try {
            db = this.getReadableDatabase();
            String[] columns = { "id", "username", "password" };
            String selection = "username = ? AND password = ?";
            String[] selectionArgs = { username, password };

            cursor = db.query("user", columns, selection, selectionArgs, null, null, null);
            if (cursor.moveToFirst()) {
                int id = cursor.getInt(cursor.getColumnIndex("id"));
                String dbUsername = cursor.getString(cursor.getColumnIndex("username"));
                String dbPassword = cursor.getString(cursor.getColumnIndex("password"));

                user = new User(id, dbUsername, dbPassword);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Log lỗi nếu cần thiết
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            if (db != null) {
                db.close();
            }
        }

        return user;
    }




}

