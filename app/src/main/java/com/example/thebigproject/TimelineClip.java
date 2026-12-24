// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

// One block on the timeline: a video, a sound or a subtitle
public class TimelineClip {
    public static final int TRACK_VIDEO = 0;
    public static final int TRACK_AUDIO = 1;
    public static final int TRACK_TEXT = 2;

    private final String title;
    private final int track;
    private final float startTime; // seconds
    private final float endTime;   // seconds

    public TimelineClip(String title, int track, float startTime, float endTime) {
        this.title = title;
        this.track = track;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getTitle() {
        return title;
    }

    public int getTrack() {
        return track;
    }

    public float getStartTime() {
        return startTime;
    }

    public float getEndTime() {
        return endTime;
    }
}
