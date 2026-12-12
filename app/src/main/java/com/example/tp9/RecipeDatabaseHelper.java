package com.example.tp9;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class RecipeDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "recipe_book.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_RECIPE = "Recipe";
    public static final String COLUMN_ID = "ID";
    public static final String COLUMN_TITLE = "TITLE";
    public static final String COLUMN_STEPS = "STEPS";
    public static final String COLUMN_KEYWORDS = "KEYWORDS";

    public RecipeDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_RECIPE + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITLE + " VARCHAR(30) UNIQUE, " +
                COLUMN_STEPS + " VARCHAR(300), " +
                COLUMN_KEYWORDS + " VARCHAR(30))";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPE);
        onCreate(db);
    }

    // Insert a recipe
    public long insertRecipe(String title, String steps, String keywords) {
        if (recipeExists(title)) {
            return -1; // Already exists
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_STEPS, steps);
        values.put(COLUMN_KEYWORDS, keywords);
        long id = db.insert(TABLE_RECIPE, null, values);
        db.close();
        return id;
    }

    // Check if recipe exists by title
    public boolean recipeExists(String title) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPE,
                new String[]{COLUMN_ID},
                COLUMN_TITLE + " = ?",
                new String[]{title},
                null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) {
            cursor.close();
        }
        db.close();
        return exists;
    }

    // Get recipe details by title
    public RecipeModel getRecipeByTitle(String title) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPE,
                new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_STEPS, COLUMN_KEYWORDS},
                COLUMN_TITLE + " LIKE ?",
                new String[]{title},
                null, null, null);

        RecipeModel recipe = null;
        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String t = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
            String s = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STEPS));
            String k = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KEYWORDS));
            recipe = new RecipeModel(id, t, s, k);
            cursor.close();
        }
        db.close();
        return recipe;
    }

    // Search recipes by title or keyword
    public Cursor searchRecipes(String query) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_TITLE + " LIKE ? OR " + COLUMN_KEYWORDS + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + query + "%", "%" + query + "%"};
        return db.query(TABLE_RECIPE, null, selection, selectionArgs, null, null, null);
    }

    // Get all recipes
    public Cursor getAllRecipes() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RECIPE, null, null, null, null, null, COLUMN_TITLE + " ASC");
    }

    // Delete a recipe by title
    public int deleteRecipe(String title) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_RECIPE, COLUMN_TITLE + " = ?", new String[]{title});
        db.close();
        return rowsAffected;
    }
}
