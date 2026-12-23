package com.example.thebigproject;

public class ProjectModel {
    private final String title;
    private final String dateSubtitle;

    public ProjectModel(String title, String dateSubtitle) {
        this.title = title;
        this.dateSubtitle = dateSubtitle;
    }

    public String getTitle() {
        return title;
    }

    public String getDateSubtitle() {
        return dateSubtitle;
    }
}