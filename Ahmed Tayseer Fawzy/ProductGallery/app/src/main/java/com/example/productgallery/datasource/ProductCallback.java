package com.example.productgallery.datasource;

import com.example.productgallery.model.Product;

import java.util.List;

public interface ProductCallback {
    void onSuccess(List<Product> products);

    void onError(String message);
}