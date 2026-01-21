package com.example.productgallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;

public class ProductFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_PRICE = "price";
    private static final String ARG_BRAND = "brand";
    private static final String ARG_DESC = "description";
    private static final String ARG_RATING = "rating";
    private static final String ARG_IMAGE = "image";

    public static ProductFragment newInstance(Product product) {
        ProductFragment fragment = new ProductFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, product.getTitle());
        args.putDouble(ARG_PRICE, product.getPrice());
        args.putString(ARG_BRAND, product.getBrand());
        args.putString(ARG_DESC, product.getDescription());
        args.putFloat(ARG_RATING, product.getRating());
        args.putString(ARG_IMAGE, product.getThumbnail());
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.item_product, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView imgProduct = view.findViewById(R.id.imgProduct);
        TextView txtTitle = view.findViewById(R.id.txtTitle);
        TextView txtPrice = view.findViewById(R.id.txtPrice);
        TextView txtBrand = view.findViewById(R.id.txtBrand);
        TextView txtDescription = view.findViewById(R.id.txtDescription);
        RatingBar ratingBar = view.findViewById(R.id.ratingBar);

        if (getArguments() != null) {
            txtTitle.setText(getArguments().getString(ARG_TITLE));
            txtPrice.setText("$" + getArguments().getDouble(ARG_PRICE));
            txtBrand.setText(getArguments().getString(ARG_BRAND));
            txtDescription.setText(getArguments().getString(ARG_DESC));
            ratingBar.setRating(getArguments().getFloat(ARG_RATING));

            Glide.with(this)
                    .load(getArguments().getString(ARG_IMAGE))
                    .into(imgProduct);
        }
    }
}