package com.example.myapplication;

public class Module {
    private final int id;
    private final String title;
    private final String description;
    private final boolean favorite;

    public Module(int id, String title, String description, boolean favorite) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.favorite = favorite;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isFavorite() { return favorite; }
}