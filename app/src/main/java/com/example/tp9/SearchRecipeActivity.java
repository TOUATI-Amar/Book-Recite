package com.example.tp9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SearchRecipeActivity extends AppCompatActivity {

    private EditText etSearchQuery;
    private RecipeDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_recipe);

        dbHelper = new RecipeDatabaseHelper(this);

        etSearchQuery = findViewById(R.id.etSearchQuery);
        Button btnSearch = findViewById(R.id.btnSearchAction);
        Button btnBack = findViewById(R.id.btnBackSearch);

        btnSearch.setOnClickListener(v -> performSearch());
        btnBack.setOnClickListener(v -> finish());
    }

    private void performSearch() {
        String query = etSearchQuery.getText().toString().trim();
        if (query.isEmpty()) {
            Toast.makeText(this, "Please enter a search term!", Toast.LENGTH_SHORT).show();
            return;
        }

        RecipeModel recipe = dbHelper.getRecipeByTitle(query);
        if (recipe != null) {
            Intent intent = new Intent(SearchRecipeActivity.this, RecipeDetailActivity.class);
            intent.putExtra("TITLE", recipe.getTitle());
            intent.putExtra("KEYWORDS", recipe.getKeywords());
            intent.putExtra("STEPS", recipe.getSteps());
            startActivity(intent);
        } else {
            Toast.makeText(this, "Error: Recipe not found!", Toast.LENGTH_SHORT).show();
        }
    }
}
