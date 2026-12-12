package com.example.tp9;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListRecipesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_recipes);

        ListView listView = findViewById(R.id.listViewRecipes);
        Button btnBack = findViewById(R.id.btnBackList);

        RecipeDatabaseHelper dbHelper = new RecipeDatabaseHelper(this);
        ArrayList<String> recipeList = new ArrayList<>();

        Cursor cursor = dbHelper.getAllRecipes();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String title = cursor.getString(cursor.getColumnIndexOrThrow(RecipeDatabaseHelper.COLUMN_TITLE));
                String keywords = cursor.getString(cursor.getColumnIndexOrThrow(RecipeDatabaseHelper.COLUMN_KEYWORDS));
                recipeList.add(title + (keywords != null && !keywords.isEmpty() ? " (" + keywords + ")" : ""));
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (recipeList.isEmpty()) {
            Toast.makeText(this, "No recipes found in database.", Toast.LENGTH_SHORT).show();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, recipeList);
        listView.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
    }
}
