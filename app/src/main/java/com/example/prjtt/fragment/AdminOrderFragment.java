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
import com.example.prjtt.adapter.OrderAdapter;
import com.example.prjtt.dao.OrderDAO;
import com.example.prjtt.model.Order;
import java.util.ArrayList;

public class AdminOrderFragment extends Fragment {
    private RecyclerView rvAdminOrders;
    private OrderDAO orderDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_order, container, false);

        rvAdminOrders = view.findViewById(R.id.rvAdminOrders);
        orderDAO = new OrderDAO(getContext());

        ArrayList<Order> list = orderDAO.getAll();
        OrderAdapter adapter = new OrderAdapter(list);
        rvAdminOrders.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAdminOrders.setAdapter(adapter);

        return view;
    }
}
