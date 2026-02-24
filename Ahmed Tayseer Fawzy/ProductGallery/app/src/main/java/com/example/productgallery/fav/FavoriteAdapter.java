package com.example.productgallery.fav;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.productgallery.R;
import com.example.productgallery.model.Product;

import java.util.ArrayList;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavViewHolder> {

    private List<Product> favList = new ArrayList<>();
    private final OnFavoriteClickListener listener;

    public FavoriteAdapter(OnFavoriteClickListener listener) {
        this.listener = listener;
    }

    public void setFavList(List<Product> products) {
        this.favList = products;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new FavViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavViewHolder holder, int position) {
        holder.bind(favList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return favList.size();
    }

    static class FavViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView txtTitle, txtPrice;
        ImageButton btnFav;

        public FavViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            btnFav = itemView.findViewById(R.id.btnFav);
        }

        public void bind(final Product product, final OnFavoriteClickListener listener) {
            txtTitle.setText(product.getTitle());
            txtPrice.setText("$" + product.getPrice());
            Glide.with(itemView.getContext()).load(product.getThumbnail()).into(imgProduct);

            btnFav.setImageResource(android.R.drawable.btn_star_big_on);

            btnFav.setOnClickListener(v -> listener.onRemoveClick(product));
        }
    }
}