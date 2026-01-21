package com.example.productgallery;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

public class ProductFragmentAdapter extends FragmentStateAdapter {

    private final List<Product> productList;

    public ProductFragmentAdapter(@NonNull FragmentActivity fragmentActivity, List<Product> productList) {
        super(fragmentActivity);
        this.productList = productList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return ProductFragment.newInstance(productList.get(position));
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}