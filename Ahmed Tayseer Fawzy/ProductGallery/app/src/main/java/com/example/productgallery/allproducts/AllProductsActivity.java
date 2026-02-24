package com.example.productgallery.allproducts;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productgallery.R;
import com.example.productgallery.datasource.ProductCallback;
import com.example.productgallery.datasource.local.LocalDataSource;
import com.example.productgallery.datasource.remote.RemoteDataSource;
import com.example.productgallery.fav.FavActivity;
import com.example.productgallery.model.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements OnProductClickListener {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private ProductAdapter adapter;
    private RemoteDataSource remoteDataSource;
    private LocalDataSource localDataSource;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        FloatingActionButton fab = findViewById(R.id.fabToFav);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this);
        recyclerView.setAdapter(adapter);

        mainHandler = new Handler(Looper.getMainLooper());
        remoteDataSource = new RemoteDataSource();
        localDataSource = new LocalDataSource(this);

        fetchProducts();

        fab.setOnClickListener(v -> {
            Intent intent = new Intent(AllProductsActivity.this, FavActivity.class);
            startActivity(intent);
        });
    }

    private void fetchProducts() {
        progressBar.setVisibility(View.VISIBLE);

        remoteDataSource.fetchProducts(new ProductCallback() {
            @Override
            public void onSuccess(List<Product> products) {
                mainHandler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    adapter.setProductList(products);
                });
            }

            @Override
            public void onError(String message) {
                mainHandler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(AllProductsActivity.this, message, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    @Override
    public void onProductClick(Product product) {
        Toast.makeText(this, "Clicked: " + product.getTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onFavClick(Product product) {
        localDataSource.addFavorite(product);
        Toast.makeText(this, "Added to Favorites", Toast.LENGTH_SHORT).show();
    }
}