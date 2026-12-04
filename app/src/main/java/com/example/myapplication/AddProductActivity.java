package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityAddProductBinding;

public class AddProductActivity extends AppCompatActivity {

    // غيّر الأسماء حسب الصور اللي حطيتها في drawable
    private final int[] images = {
            R.drawable.photo1,
            R.drawable.photo2,
            R.drawable.photo3
    };

    private ActivityAddProductBinding binding;
    private int selectedImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddProductBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Add Product");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        selectedImage = images[0];
        binding.ivPreview.setImageResource(selectedImage);
        buildImagePicker();

        binding.btnSave.setOnClickListener(v -> saveProduct());
    }

    private void saveProduct() {
        String name = binding.etName.getText().toString().trim();
        String description = binding.etDescription.getText().toString().trim();
        String priceText = binding.etPrice.getText().toString().trim();

        if (name.isEmpty()) {
            binding.etName.setError("Name is required");
            return;
        }
        if (description.isEmpty()) {
            binding.etDescription.setError("Description is required");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            binding.etPrice.setError("Enter a valid price");
            return;
        }

        Product product = new Product(name, description, price, selectedImage);
        AppDatabase.databaseExecutor.execute(() ->
                AppDatabase.getDatabase(this).productDao().insert(product));

        Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
        finish();
    }

    // يعرض الصور الجاهزة كصور صغيرة ليختار المستخدم منها
    private void buildImagePicker() {
        float density = getResources().getDisplayMetrics().density;
        int size = (int) (80 * density);
        int margin = (int) (8 * density);

        for (int res : images) {
            ImageView thumb = new ImageView(this);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(size, size);
            lp.setMarginEnd(margin);
            thumb.setLayoutParams(lp);
            thumb.setScaleType(ImageView.ScaleType.CENTER_CROP);
            thumb.setImageResource(res);
            thumb.setTag(res);
            thumb.setOnClickListener(v -> {
                selectedImage = res;
                binding.ivPreview.setImageResource(res);
                highlightSelected();
            });
            binding.imageContainer.addView(thumb);
        }
        highlightSelected();
    }

    private void highlightSelected() {
        for (int i = 0; i < binding.imageContainer.getChildCount(); i++) {
            View child = binding.imageContainer.getChildAt(i);
            child.setAlpha(((int) child.getTag()) == selectedImage ? 1f : 0.4f);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}