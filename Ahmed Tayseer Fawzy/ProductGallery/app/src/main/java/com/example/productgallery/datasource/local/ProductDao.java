package com.example.productgallery.datasource.local;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.productgallery.model.Product;

import java.util.List;

@Dao
public interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
        //for upserting by override using pk
    void insertFav(Product product);

    @Delete
    void deleteFav(Product product);

    @Query("SELECT * FROM fav_products")
    List<Product> getAllFavs();
}