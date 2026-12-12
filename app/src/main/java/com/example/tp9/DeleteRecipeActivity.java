package com.example.tp9;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DeleteRecipeActivity extends AppCompatActivity {

    private EditText etDeleteTitle;
    private RecipeDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_recipe);

        dbHelper = new RecipeDatabaseHelper(this);

        etDeleteTitle = findViewById(R.id.etDeleteTitle);
        Button btnDelete = findViewById(R.id.btnDeleteAction);
        Button btnBack = findViewById(R.id.btnBackDelete);

        btnDelete.setOnClickListener(v -> performDelete());
        btnBack.setOnClickListener(v -> finish());
    }

    private void performDelete() {
        String title = etDeleteTitle.getText().toString().trim();
        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a recipe title!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!dbHelper.recipeExists(title)) {
            Toast.makeText(this, "Error: Recipe not found in database!", Toast.LENGTH_SHORT).show();
            return;
        }

        int rows = dbHelper.deleteRecipe(title);
        if (rows > 0) {
            Toast.makeText(this, "Recipe deleted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error: Could not delete recipe.", Toast.LENGTH_SHORT).show();
        }
    }
}
