package com.example.productgallery.fav;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productgallery.R;
import com.example.productgallery.datasource.ProductCallback;
import com.example.productgallery.datasource.local.LocalDataSource;
import com.example.productgallery.model.Product;

import java.util.List;

public class FavActivity extends AppCompatActivity implements OnFavoriteClickListener {

    private RecyclerView recyclerView;
    private FavoriteAdapter adapter;
    private LocalDataSource localDataSource;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav);

        recyclerView = findViewById(R.id.favRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FavoriteAdapter(this);
        recyclerView.setAdapter(adapter);

        mainHandler = new Handler(Looper.getMainLooper());
        localDataSource = new LocalDataSource(this);

        loadFavorites();
    }

    private void loadFavorites() {
        localDataSource.getFavorites(new ProductCallback() {
            @Override
            public void onSuccess(List<Product> products) {
                mainHandler.post(() -> adapter.setFavList(products));
            }

            @Override
            public void onError(String message) {
                mainHandler.post(() ->
                        Toast.makeText(FavActivity.this, message, Toast.LENGTH_SHORT).show()
                );
            }
        });
    }

    @Override
    public void onRemoveClick(Product product) {
        localDataSource.removeFavorite(product);
        loadFavorites();
        Toast.makeText(this, "Removed from Favorites", Toast.LENGTH_SHORT).show();
    }
}