# TP 9 — Recipe Book (SQLite) Walkthrough

Completed the implementation of **TP 9: Recipe Book (SQLite)** based on the Android Development Practical Exercises (Dr. Sabri Ghazi).

## Summary of Implementation

### 1. Database & Model
- **[RecipeModel.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/RecipeModel.java)**: Represents a cooking recipe with `id`, `title`, `steps`, and `keywords`.
- **[RecipeDatabaseHelper.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/RecipeDatabaseHelper.java)**: Extends `SQLiteOpenHelper` creating the `Recipe` table (`ID INTEGER PRIMARY KEY AUTOINCREMENT`, `TITLE VARCHAR(30) UNIQUE`, `STEPS VARCHAR(300)`, `KEYWORDS VARCHAR(30)`). Implements CRUD operations (insertion with uniqueness check, search by title/keyword, and deletion).

### 2. User Interface & Activities
- **Home Page ([MainActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/MainActivity.java) / [activity_main.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_main.xml))**: Main menu with navigation buttons to Add, Search, Delete, and View All recipes.
- **Add Page ([AddRecipeActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/AddRecipeActivity.java) / [activity_add_recipe.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_add_recipe.xml))**: Form to add new recipes with strict validation:
  - Non-empty title check.
  - Column size enforcement (Title $\le$ 30, Keywords $\le$ 30, Steps $\le$ 300).
  - Duplicate title refusal (`recipeExists` check).
- **Search Page ([SearchRecipeActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/SearchRecipeActivity.java) / [activity_search_recipe.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_search_recipe.xml))**: Searches the database and opens detail view or displays an error if not found.
- **Recipe Detail Page ([RecipeDetailActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/RecipeDetailActivity.java) / [activity_recipe_detail.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_recipe_detail.xml))**: Displays full recipe details (Title, Keywords, Steps).
- **Delete Page ([DeleteRecipeActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/DeleteRecipeActivity.java) / [activity_delete_recipe.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_delete_recipe.xml))**: Deletes recipes by title with existence validation and error messaging.
- **View All Recipes ([ListRecipesActivity.java](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/java/com/example/tp9/ListRecipesActivity.java) / [activity_list_recipes.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/res/layout/activity_list_recipes.xml))**: Bonus feature listing all stored recipes in a `ListView`.

### 3. Verification & Build
- Registered all activities in [AndroidManifest.xml](file:///C:/Users/amart/Desktop/my office/Etude Univairsitaire/L3/dev mobile/tp9/app/src/main/AndroidManifest.xml).
- Ran Gradle build (`app:assembleDebug`) successfully with no errors.
