package com.example.prjtt.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.prjtt.model.DatabaseHelper;
import com.example.prjtt.model.Product;
import java.util.ArrayList;

public class ProductDAO {
    private DatabaseHelper dbHelper;

    public ProductDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long insert(Product product) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category_id", product.getCategoryId());
        values.put("name", product.getName());
        values.put("description", product.getDescription());
        values.put("price_buy", product.getPriceBuy());
        values.put("price_sale", product.getPriceSale());
        values.put("thumbnail", product.getThumbnail());
        long id = db.insert("Product", null, values);
        db.close();
        return id;
    }

    public ArrayList<Product> getAll() {
        ArrayList<Product> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT p.*, c.name as category_name FROM Product p LEFT JOIN Category c ON p.category_id = c.id", null);
        if (cursor.moveToFirst()) {
            do {
                Product p = new Product(
                        cursor.getInt(0),
                        cursor.getInt(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getDouble(4),
                        cursor.getDouble(5),
                        cursor.getBlob(6)
                );
                p.setCategoryName(cursor.getString(7));
                list.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public int update(Product product) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category_id", product.getCategoryId());
        values.put("name", product.getName());
        values.put("description", product.getDescription());
        values.put("price_buy", product.getPriceBuy());
        values.put("price_sale", product.getPriceSale());
        values.put("thumbnail", product.getThumbnail());
        int res = db.update("Product", values, "id=?", new String[]{String.valueOf(product.getId())});
        db.close();
        return res;
    }

    public int delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int res = db.delete("Product", "id=?", new String[]{String.valueOf(id)});
        db.close();
        return res;
    }
}
