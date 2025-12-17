package com.example.app3_catalogue;

public class CatalogueItem {
    public String title;
    public String description;
    public int imageResId;

    public CatalogueItem(String title, String description, int imageResId) {
        this.title = title;
        this.description = description;
        this.imageResId = imageResId;
    }
}