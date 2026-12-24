// חלקים בקובץ הזה נוצרו בעזרת AI (Claude)
package com.example.thebigproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Editor extends BaseActivity {

    private static final int DEMO_START_TIME = 15; // seconds

    private TimelineView timelineView;
    private SeekBar seekBar;
    private TextView tvCurrentTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_editor);

        // Click Back button -> Returns to the previous screen
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Buttons that open another screen
        findViewById(R.id.btnExport).setOnClickListener(v ->
                startActivity(new Intent(this, ExportActivity.class)));
        findViewById(R.id.btnSubtitles).setOnClickListener(v ->
                startActivity(new Intent(this, CaptionsActivity.class)));
        findViewById(R.id.btnAddVideo).setOnClickListener(v -> {
            Intent intent = new Intent(this, ImportActivity.class);
            intent.putExtra(ImportActivity.EXTRA_FROM_EDITOR, true);
            startActivity(intent);
        });

        // Buttons without logic yet
        setComingSoon(R.id.btnCut, R.string.btn_cut);
        setComingSoon(R.id.btnMusic, R.string.btn_music);
        setComingSoon(R.id.btnPlayPause, R.string.cd_play_pause);

        setupTimeline();
    }

    // Connects the timeline, the seek bar and the time text to each other
    private void setupTimeline() {
        timelineView = findViewById(R.id.timelineView);
        seekBar = findViewById(R.id.seekBarVideo);
        tvCurrentTime = findViewById(R.id.tvCurrentTime);

        timelineView.setClips(createDemoClips(), seekBar.getMax());

        // Drag on the timeline -> Moves the seek bar
        timelineView.setOnTimeChangedListener(seconds -> seekBar.setProgress((int) seconds));

        // The seek bar changed -> Updates the time text, and the timeline if the user moved the bar
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                tvCurrentTime.setText(formatTime(progress));
                if (fromUser) {
                    timelineView.setCurrentTime(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar bar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar bar) {
            }
        });

        seekBar.setProgress(DEMO_START_TIME);
        timelineView.setCurrentTime(DEMO_START_TIME);
    }

    // After a rotation Android restores the seek bar, so the timeline has to follow it
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        timelineView.setCurrentTime(seekBar.getProgress());
    }

    private List<TimelineClip> createDemoClips() {
        List<TimelineClip> clips = new ArrayList<>();
        clips.add(new TimelineClip(getString(R.string.track_video_clip1), TimelineClip.TRACK_VIDEO, 0, 45));
        clips.add(new TimelineClip(getString(R.string.track_video_clip2), TimelineClip.TRACK_VIDEO, 45, 90));
        clips.add(new TimelineClip(getString(R.string.track_audio_demo), TimelineClip.TRACK_AUDIO, 8, 75));
        clips.add(new TimelineClip(getString(R.string.track_subtitles_demo1), TimelineClip.TRACK_TEXT, 5, 30));
        clips.add(new TimelineClip(getString(R.string.track_subtitles_demo2), TimelineClip.TRACK_TEXT, 33, 63));
        return clips;
    }

    // 75 seconds -> "01:15"
    private String formatTime(int seconds) {
        return String.format(Locale.US, "%02d:%02d", seconds / 60, seconds % 60);
    }
}
