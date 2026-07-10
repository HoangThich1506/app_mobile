package com.example.prjtt.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.prjtt.fragment.AccountFragment;
import com.example.prjtt.fragment.CartFragment;
import com.example.prjtt.fragment.HomeFragment;
import com.example.prjtt.fragment.ProductFragment;

public class MainStateAdapter extends FragmentStateAdapter {
    public MainStateAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position)
        {
            case 0: return new HomeFragment();
            case 1: return new ProductFragment();
            case 2: return new CartFragment();
            case 3: return new AccountFragment();
            default: return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}