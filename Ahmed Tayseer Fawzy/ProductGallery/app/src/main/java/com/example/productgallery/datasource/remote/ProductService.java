package com.example.productgallery.datasource.remote;

import com.example.productgallery.model.ProductResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductService {
    @GET("products")
    Call<ProductResponse> getProducts();
}