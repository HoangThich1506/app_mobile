package com.example.prjtt.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.AdminActivity;
import com.example.prjtt.R;
import com.example.prjtt.adapter.CategoryHomeAdapter;
import com.example.prjtt.adapter.ProductAdapter;
import com.example.prjtt.dao.CategoryDAO;
import com.example.prjtt.dao.ProductDAO;
import com.example.prjtt.model.Category;
import com.example.prjtt.model.Product;
import java.util.ArrayList;

public class HomeFragment extends Fragment {
    private RecyclerView rvFeaturedProducts, rvCategories;
    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvFeaturedProducts = view.findViewById(R.id.rvFeaturedProducts);
        rvCategories = view.findViewById(R.id.rvCategories);
        productDAO = new ProductDAO(getContext());
        categoryDAO = new CategoryDAO(getContext());

        ArrayList<Product> productList = productDAO.getAll();
        ProductAdapter productAdapter = new ProductAdapter(productList, true);
        rvFeaturedProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rvFeaturedProducts.setAdapter(productAdapter);

        ArrayList<Category> categoryList = categoryDAO.getAll();
        CategoryHomeAdapter categoryAdapter = new CategoryHomeAdapter(categoryList);
        rvCategories.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);

        view.findViewById(R.id.btnGoAdmin).setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), AdminActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
