// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

// A clip that can be imported into the project
public class ClipModel {
    private final String name;
    private final String duration;

    public ClipModel(String name, String duration) {
        this.name = name;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getDuration() {
        return duration;
    }
}
