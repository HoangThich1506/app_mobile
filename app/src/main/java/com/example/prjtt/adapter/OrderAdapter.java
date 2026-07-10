package com.example.prjtt.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.R;
import com.example.prjtt.model.Order;
import java.text.DecimalFormat;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {
    private List<Order> list;

    public OrderAdapter(List<Order> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Order o = list.get(position);
        holder.tvOrderId.setText("Đơn hàng #" + o.getId());
        holder.tvOrderInfo.setText("User #" + o.getUserId() + " | " + o.getOrderDate());
        DecimalFormat df = new DecimalFormat("#,### đ");
        holder.tvOrderPrice.setText(df.format(o.getTotalMoney()));
        holder.tvOrderStatus.setText(o.getStatus());
        // Simple color logic for status
        if ("Completed".equalsIgnoreCase(o.getStatus())) {
            holder.tvOrderStatus.setBackgroundResource(R.drawable.bg_tag_green);
            holder.tvOrderStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
        } else {
            holder.tvOrderStatus.setBackgroundResource(R.drawable.bg_tag_gray);
            holder.tvOrderStatus.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.darker_gray));
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvOrderInfo, tvOrderPrice, tvOrderStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tvOrderId);
            tvOrderInfo = itemView.findViewById(R.id.tvOrderInfo);
            tvOrderPrice = itemView.findViewById(R.id.tvOrderPrice);
            tvOrderStatus = itemView.findViewById(R.id.tvOrderStatus);
        }
    }
}
