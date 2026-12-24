// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// The timeline of the editor, drawn by us in onDraw.
// The red line stays in the middle and the clips move under it.
// Time goes from right to left, like the rest of the Hebrew screen.
public class TimelineView extends View {

    // Tells the screen that the user dragged the timeline
    public interface OnTimeChangedListener {
        void onTimeChanged(float seconds);
    }

    private static final int TRACK_COUNT = 3;
    private static final int RULER_STEP = 15; // a time label every 15 seconds
    private static final float DP_PER_SECOND = 8;

    private final Paint clipPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint clipTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint labelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint playheadPaint = new Paint();
    private final RectF clipRect = new RectF();

    private final int[] trackColors;
    private final String[] trackNames;

    private List<TimelineClip> clips = new ArrayList<>();
    private float totalTime = 0;   // seconds
    private float currentTime = 0; // seconds
    private float lastTouchX;
    private OnTimeChangedListener listener;

    public TimelineView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        // The place in each array is the track number from TimelineClip
        trackColors = new int[]{
                ContextCompat.getColor(context, R.color.editor_track_video),
                ContextCompat.getColor(context, R.color.editor_track_audio),
                ContextCompat.getColor(context, R.color.editor_track_text)
        };
        trackNames = new String[]{
                context.getString(R.string.track_video_title),
                context.getString(R.string.track_audio_title),
                context.getString(R.string.track_subtitles_title)
        };

        clipTextPaint.setColor(ContextCompat.getColor(context, R.color.white));
        clipTextPaint.setTextSize(dp(12));
        clipTextPaint.setTextAlign(Paint.Align.RIGHT);

        labelPaint.setColor(ContextCompat.getColor(context, R.color.text_secondary));
        labelPaint.setTextSize(dp(11));

        playheadPaint.setColor(ContextCompat.getColor(context, R.color.editor_playhead));
        playheadPaint.setStrokeWidth(dp(2));
    }

    public void setClips(List<TimelineClip> clips, float totalTime) {
        this.clips = clips;
        this.totalTime = totalTime;
        invalidate(); // Draw again
    }

    public void setCurrentTime(float seconds) {
        // Stay between 0 and the end of the video
        currentTime = Math.max(0, Math.min(seconds, totalTime));
        invalidate();
    }

    public void setOnTimeChangedListener(OnTimeChangedListener listener) {
        this.listener = listener;
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        drawRuler(canvas);
        drawTracks(canvas);

        float middle = getWidth() / 2f;
        canvas.drawLine(middle, dp(24), middle, getHeight(), playheadPaint);
    }

    // The times at the top: 00:00, 00:15, 00:30...
    private void drawRuler(Canvas canvas) {
        labelPaint.setTextAlign(Paint.Align.CENTER);
        for (int time = 0; time <= totalTime; time += RULER_STEP) {
            String text = String.format(Locale.US, "%02d:%02d", time / 60, time % 60);
            canvas.drawText(text, timeToX(time), dp(20), labelPaint);
        }
    }

    // The name of each track, and its clips below the name
    private void drawTracks(Canvas canvas) {
        float rulerHeight = dp(28);
        float nameHeight = dp(18);
        float trackHeight = (getHeight() - rulerHeight) / TRACK_COUNT;
        float clipHeight = Math.min(dp(44), trackHeight - nameHeight - dp(6));
        trackHeight = nameHeight + clipHeight + dp(6);

        labelPaint.setTextAlign(Paint.Align.RIGHT);
        for (int track = 0; track < TRACK_COUNT; track++) {
            float top = rulerHeight + track * trackHeight;
            canvas.drawText(trackNames[track], getWidth() - dp(12), top + dp(12), labelPaint);

            for (TimelineClip clip : clips) {
                if (clip.getTrack() == track) {
                    drawClip(canvas, clip, top + nameHeight, clipHeight);
                }
            }
        }
    }

    private void drawClip(Canvas canvas, TimelineClip clip, float top, float height) {
        // The end is on the left side, because time goes from right to left
        float left = timeToX(clip.getEndTime()) + dp(2);
        float right = timeToX(clip.getStartTime()) - dp(2);
        clipRect.set(left, top, right, top + height);

        clipPaint.setColor(trackColors[clip.getTrack()]);
        canvas.drawRoundRect(clipRect, dp(6), dp(6), clipPaint);

        // Cut the text so it doesn't go out of the clip
        canvas.save();
        canvas.clipRect(clipRect);
        canvas.drawText(clip.getTitle(), right - dp(10), top + height / 2 + dp(4), clipTextPaint);
        canvas.restore();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                lastTouchX = event.getX();
                return true;

            case MotionEvent.ACTION_MOVE:
                float distance = event.getX() - lastTouchX;
                lastTouchX = event.getX();
                setCurrentTime(currentTime + distance / dp(DP_PER_SECOND));
                if (listener != null) {
                    listener.onTimeChanged(currentTime);
                }
                return true;

            case MotionEvent.ACTION_UP:
                performClick();
                return true;
        }
        return super.onTouchEvent(event);
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }

    // Where a time is on the screen. The current time is always in the middle.
    private float timeToX(float seconds) {
        return getWidth() / 2f - (seconds - currentTime) * dp(DP_PER_SECOND);
    }

    // dp -> pixels of this phone
    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }
}
