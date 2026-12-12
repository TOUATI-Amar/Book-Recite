package com.example.tp9;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddRecipeActivity extends AppCompatActivity {

    private EditText etTitle, etKeywords, etSteps;
    private RecipeDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_recipe);

        dbHelper = new RecipeDatabaseHelper(this);

        etTitle = findViewById(R.id.etRecipeTitle);
        etKeywords = findViewById(R.id.etRecipeKeywords);
        etSteps = findViewById(R.id.etRecipeSteps);
        Button btnSave = findViewById(R.id.btnSaveRecipe);
        Button btnBack = findViewById(R.id.btnBackAdd);

        btnSave.setOnClickListener(v -> saveRecipe());
        btnBack.setOnClickListener(v -> finish());
    }

    private void saveRecipe() {
        String title = etTitle.getText().toString().trim();
        String keywords = etKeywords.getText().toString().trim();
        String steps = etSteps.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Title cannot be empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (title.length() > 30) {
            Toast.makeText(this, "Title exceeds 30 characters limit!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (keywords.length() > 30) {
            Toast.makeText(this, "Keywords exceed 30 characters limit!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (steps.length() > 300) {
            Toast.makeText(this, "Steps exceed 300 characters limit!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.recipeExists(title)) {
            Toast.makeText(this, "Error: Recipe with this title already exists!", Toast.LENGTH_LONG).show();
            return;
        }

        long result = dbHelper.insertRecipe(title, steps, keywords);
        if (result != -1) {
            Toast.makeText(this, "Recipe added successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to add recipe.", Toast.LENGTH_SHORT).show();
        }
    }
}
