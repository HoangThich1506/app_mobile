package com.example.prjtt.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.prjtt.fragment.AdminCategoryFragment;
import com.example.prjtt.fragment.AdminOrderFragment;
import com.example.prjtt.fragment.AdminProductFragment;
import com.example.prjtt.fragment.AdminUserFragment;
import com.example.prjtt.fragment.DashboardFragment;

public class AdminStateAdapter extends FragmentStateAdapter {
    public AdminStateAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position)
        {
            case 0: return new DashboardFragment();
            case 1: return new AdminProductFragment();
            case 2: return new AdminCategoryFragment();
            case 3: return new AdminOrderFragment();
            case 4: return new AdminUserFragment();
            default: return new DashboardFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
