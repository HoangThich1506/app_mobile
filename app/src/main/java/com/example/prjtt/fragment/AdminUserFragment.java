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
import com.example.prjtt.adapter.UserAdapter;
import com.example.prjtt.dao.UserDAO;
import com.example.prjtt.model.User;
import java.util.ArrayList;

public class AdminUserFragment extends Fragment {
    private RecyclerView rvAdminUsers;
    private UserDAO userDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_user, container, false);

        rvAdminUsers = view.findViewById(R.id.rvAdminUsers);
        userDAO = new UserDAO(getContext());

        ArrayList<User> list = userDAO.getAll();
        UserAdapter adapter = new UserAdapter(list);
        rvAdminUsers.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAdminUsers.setAdapter(adapter);

        return view;
    }
}
