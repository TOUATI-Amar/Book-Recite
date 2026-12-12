package com.example.tp9;

public class RecipeModel {
    private int id;
    private String title;
    private String steps;
    private String keywords;

    public RecipeModel(int id, String title, String steps, String keywords) {
        this.id = id;
        this.title = title;
        this.steps = steps;
        this.keywords = keywords;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
}
