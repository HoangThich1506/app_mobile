package com.example.prjtt.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "ShopDB.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUser = "CREATE TABLE User (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT UNIQUE, password TEXT, phone TEXT, address TEXT)";
        db.execSQL(createUser);

        String createCategory = "CREATE TABLE Category (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT)";
        db.execSQL(createCategory);

        String createProduct = "CREATE TABLE Product (id INTEGER PRIMARY KEY AUTOINCREMENT, category_id INTEGER, name TEXT, description TEXT, price_buy REAL, price_sale REAL, thumbnail BLOB, FOREIGN KEY(category_id) REFERENCES Category(id))";
        db.execSQL(createProduct);

        String createOrder = "CREATE TABLE Orders (id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, order_date TEXT, status TEXT, total_money REAL, FOREIGN KEY(user_id) REFERENCES User(id))";
        db.execSQL(createOrder);

        String createOrderDetail = "CREATE TABLE OrderDetail (id INTEGER PRIMARY KEY AUTOINCREMENT, order_id INTEGER, product_id INTEGER, quantity INTEGER, price REAL, FOREIGN KEY(order_id) REFERENCES Orders(id), FOREIGN KEY(product_id) REFERENCES Product(id))";
        db.execSQL(createOrderDetail);

        // Seed data
        db.execSQL("INSERT INTO Category (name) VALUES ('Laptop'), ('Điện thoại'), ('Phụ kiện'), ('RAM'), ('Ổ cứng')");
        db.execSQL("INSERT INTO User (name, email, password, phone, address) VALUES ('Nguyen Van An', 'an@gmail.com', '123', '0901000001', 'Ha Noi')");
        db.execSQL("INSERT INTO Product (category_id, name, description, price_buy, price_sale) VALUES (1, 'Laptop Dell', 'Laptop Dell Core i5', 12000000, 15000000)");
        db.execSQL("INSERT INTO Product (category_id, name, description, price_buy, price_sale) VALUES (1, 'Laptop HP', 'Laptop HP Pavilion', 14000000, 18000000)");
        db.execSQL("INSERT INTO Product (category_id, name, description, price_buy, price_sale) VALUES (2, 'iPhone 15', 'Apple iPhone 15', 18000000, 22000000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS OrderDetail");
        db.execSQL("DROP TABLE IF EXISTS Orders");
        db.execSQL("DROP TABLE IF EXISTS Product");
        db.execSQL("DROP TABLE IF EXISTS Category");
        db.execSQL("DROP TABLE IF EXISTS User");
        onCreate(db);
    }
}
