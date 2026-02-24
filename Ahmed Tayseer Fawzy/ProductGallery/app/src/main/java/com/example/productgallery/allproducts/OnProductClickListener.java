package com.example.productgallery.allproducts;

import com.example.productgallery.model.Product;

public interface OnProductClickListener {
    void onProductClick(Product product);

    void onFavClick(Product product);
}