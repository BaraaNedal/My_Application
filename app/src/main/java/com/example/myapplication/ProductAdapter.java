package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.databinding.ItemProductBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    public interface OnItemLongClickListener {
        void onItemLongClick(Product product);
    }

    private List<Product> products = new ArrayList<>();
    private final OnItemLongClickListener listener;

    public ProductAdapter(OnItemLongClickListener listener) {
        this.listener = listener;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemProductBinding binding = ItemProductBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = products.get(position);
        holder.binding.tvName.setText(p.name);
        holder.binding.tvDescription.setText(p.description);
        holder.binding.tvPrice.setText(String.format(Locale.US, "$%.2f", p.price));
        holder.binding.ivProduct.setImageResource(p.imageRes);

        holder.binding.getRoot().setOnLongClickListener(v -> {
            listener.onItemLongClick(p);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemProductBinding binding;

        ViewHolder(@NonNull ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}