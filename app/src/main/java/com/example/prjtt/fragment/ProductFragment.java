package com.example.prjtt.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.R;
import com.example.prjtt.adapter.ProductAdapter;
import com.example.prjtt.dao.ProductDAO;
import com.example.prjtt.model.Product;
import java.util.ArrayList;

public class ProductFragment extends Fragment {
    private RecyclerView rvProducts;
    private TextView tvProductCount;
    private ProductDAO productDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_product, container, false);

        rvProducts = view.findViewById(R.id.rvProducts);
        tvProductCount = view.findViewById(R.id.tvProductCount);
        productDAO = new ProductDAO(getContext());

        ArrayList<Product> list = productDAO.getAll();
        tvProductCount.setText(list.size() + " sản phẩm");
        
        ProductAdapter adapter = new ProductAdapter(list, true);
        rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rvProducts.setAdapter(adapter);

        return view;
    }
}
