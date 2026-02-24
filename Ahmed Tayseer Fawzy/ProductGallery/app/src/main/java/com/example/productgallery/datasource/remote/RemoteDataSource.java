package com.example.productgallery.datasource.remote;

import com.example.productgallery.datasource.ProductCallback;
import com.example.productgallery.model.ProductResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RemoteDataSource {

    private static final String BASE_URL = "https://dummyjson.com/";
    private ProductService productService;

    public RemoteDataSource() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        this.productService = retrofit.create(ProductService.class);
    }

    public void fetchProducts(ProductCallback callback) {
        productService.getProducts().enqueue(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().getProducts());
                } else {
                    callback.onError("Error Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                callback.onError("Network Failure: " + t.getMessage());
            }
        });
    }
}