package com.example.tp9;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvKeywords = findViewById(R.id.tvDetailKeywords);
        TextView tvSteps = findViewById(R.id.tvDetailSteps);
        Button btnBack = findViewById(R.id.btnBackDetail);

        String title = getIntent().getStringExtra("TITLE");
        String keywords = getIntent().getStringExtra("KEYWORDS");
        String steps = getIntent().getStringExtra("STEPS");

        tvTitle.setText(title);
        tvKeywords.setText(keywords != null && !keywords.isEmpty() ? keywords : "None");
        tvSteps.setText(steps);

        btnBack.setOnClickListener(v -> finish());
    }
}
