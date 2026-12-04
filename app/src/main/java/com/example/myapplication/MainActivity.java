package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getDatabase(this);

        ProductAdapter adapter = new ProductAdapter(this::confirmDelete);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);

        db.productDao().getAll().observe(this, products -> {
            adapter.setProducts(products);
            binding.tvEmpty.setVisibility(products.isEmpty() ? View.VISIBLE : View.GONE);
        });

        binding.fabAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddProductActivity.class)));
    }

    private void confirmDelete(Product product) {
        new AlertDialog.Builder(this)
                .setTitle("Delete product?")
                .setMessage("\"" + product.name + "\" will be removed.")
                .setPositiveButton("Delete", (d, w) ->
                        AppDatabase.databaseExecutor.execute(() ->
                                db.productDao().delete(product)))
                .setNegativeButton("Cancel", null)
                .show();
    }
}