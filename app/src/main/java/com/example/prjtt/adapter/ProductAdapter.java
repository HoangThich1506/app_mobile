package com.example.prjtt.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.prjtt.R;
import com.example.prjtt.model.Product;
import java.text.DecimalFormat;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    private List<Product> list;
    private boolean isGrid;

    public ProductAdapter(List<Product> list, boolean isGrid) {
        this.list = list;
        this.isGrid = isGrid;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout = isGrid ? R.layout.item_product_grid : R.layout.item_product_list;
        View view = LayoutInflater.from(parent.getContext()).inflate(layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = list.get(position);
        holder.tvName.setText(p.getName());
        DecimalFormat df = new DecimalFormat("#,### đ");
        holder.tvPriceSale.setText(df.format(p.getPriceSale()));
        holder.tvPriceBuy.setText(df.format(p.getPriceBuy()));
        // For simplicity, using a placeholder image
        holder.imgProduct.setImageResource(R.drawable.ic_launcher_background);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvName, tvPriceBuy, tvPriceSale;
        Button btnAddToCart;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvName = itemView.findViewById(R.id.tvProductName);
            tvPriceBuy = itemView.findViewById(R.id.tvProductPriceBuy);
            tvPriceSale = itemView.findViewById(R.id.tvProductPriceSale);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
