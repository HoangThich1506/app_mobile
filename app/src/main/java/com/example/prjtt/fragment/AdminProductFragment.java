package com.example.prjtt.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.R;
import com.example.prjtt.adapter.ProductAdapter;
import com.example.prjtt.dao.ProductDAO;
import com.example.prjtt.model.Product;
import java.util.ArrayList;

public class AdminProductFragment extends Fragment {
    private RecyclerView rvAdminProducts;
    private ProductDAO productDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_product, container, false);

        rvAdminProducts = view.findViewById(R.id.rvAdminProducts);
        productDAO = new ProductDAO(getContext());

        ArrayList<Product> list = productDAO.getAll();
        ProductAdapter adapter = new ProductAdapter(list, false);
        rvAdminProducts.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAdminProducts.setAdapter(adapter);

        return view;
    }
}
