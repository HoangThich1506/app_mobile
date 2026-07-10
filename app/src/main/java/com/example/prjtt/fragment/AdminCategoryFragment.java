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
import com.example.prjtt.adapter.CategoryAdapter;
import com.example.prjtt.dao.CategoryDAO;
import com.example.prjtt.model.Category;
import java.util.ArrayList;

public class AdminCategoryFragment extends Fragment {
    private RecyclerView rvAdminCategories;
    private CategoryDAO categoryDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_category, container, false);

        rvAdminCategories = view.findViewById(R.id.rvAdminCategories);
        categoryDAO = new CategoryDAO(getContext());

        ArrayList<Category> list = categoryDAO.getAll();
        CategoryAdapter adapter = new CategoryAdapter(list);
        rvAdminCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAdminCategories.setAdapter(adapter);

        return view;
    }
}
