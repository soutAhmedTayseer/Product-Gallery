package com.example.productgallery.datasource.local;

import android.content.Context;

import com.example.productgallery.datasource.ProductCallback;
import com.example.productgallery.db.AppDatabase;
import com.example.productgallery.model.Product;

import java.util.List;

public class LocalDataSource {
    private AppDatabase db;

    public LocalDataSource(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public void addFavorite(Product product) {
        new Thread(() -> db.productDao().insertFav(product)).start();
    }

    public void removeFavorite(Product product) {
        new Thread(() -> db.productDao().deleteFav(product)).start();
    }

    public void getFavorites(ProductCallback callback) {
        new Thread(() -> {
            try {
                List<Product> favs = db.productDao().getAllFavs();
                if (favs != null && !favs.isEmpty()) {
                    callback.onSuccess(favs);
                } else {
                    callback.onError("No favorites added yet.");
                }
            } catch (Exception e) {
                callback.onError("Database Error: " + e.getMessage());
            }
        }).start();
    }
}