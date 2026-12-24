// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

// One caption: the text, and when it starts and ends
public class CaptionModel {
    private final String text;
    private final String startTime;
    private final String endTime;

    public CaptionModel(String text, String startTime, String endTime) {
        this.text = text;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getText() {
        return text;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}
