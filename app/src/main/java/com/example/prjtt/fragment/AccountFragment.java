package com.example.prjtt.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.prjtt.R;
import com.example.prjtt.dao.UserDAO;
import com.example.prjtt.model.User;
import java.util.ArrayList;

public class AccountFragment extends Fragment {
    private TextView tvName, tvEmail, tvAvatarInitials;
    private UserDAO userDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_account, container, false);

        tvName = view.findViewById(R.id.tvAccountName);
        tvEmail = view.findViewById(R.id.tvAccountEmail);
        tvAvatarInitials = view.findViewById(R.id.tvAvatarInitials);
        
        userDAO = new UserDAO(getContext());
        ArrayList<User> users = userDAO.getAll();
        if (!users.isEmpty()) {
            User user = users.get(0);
            tvName.setText(user.getName());
            tvEmail.setText(user.getEmail());
            if (user.getName() != null && user.getName().length() >= 2) {
                tvAvatarInitials.setText(user.getName().substring(0, 2).toUpperCase());
            }
        }

        return view;
    }
}
