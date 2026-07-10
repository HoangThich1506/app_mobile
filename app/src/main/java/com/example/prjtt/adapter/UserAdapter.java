package com.example.prjtt.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.R;
import com.example.prjtt.model.User;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {
    private List<User> list;

    public UserAdapter(List<User> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        User u = list.get(position);
        holder.tvName.setText(u.getName());
        holder.tvEmailPhone.setText(u.getEmail() + " | " + u.getPhone());
        holder.tvAddress.setText(u.getAddress());
        holder.tvUserId.setText("#" + u.getId());
        if (u.getName() != null && u.getName().length() > 0) {
            holder.tvAvatar.setText(u.getName().substring(0, 1).toUpperCase());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvName, tvEmailPhone, tvAddress, tvUserId;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tvUserAvatar);
            tvName = itemView.findViewById(R.id.tvUserName);
            tvEmailPhone = itemView.findViewById(R.id.tvUserEmailPhone);
            tvAddress = itemView.findViewById(R.id.tvUserAddress);
            tvUserId = itemView.findViewById(R.id.tvUserId);
        }
    }
}
