// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// AI captions screen: automatic transcription and editing suggestions
public class CaptionsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_captions);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        setComingSoon(R.id.btnPlayPause, R.string.cd_play_pause);
        setComingSoon(R.id.btnTranscribe, R.string.captions_transcribe);
        setComingSoon(R.id.btnAiSuggestions, R.string.captions_ai_suggestions);
        setComingSoon(R.id.btnSaveCaptions, R.string.captions_save);

        RecyclerView recyclerView = findViewById(R.id.recyclerCaptions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new CaptionAdapter(createDemoCaptions(),
                caption -> showComingSoon(R.string.captions_edit)));
    }

    private List<CaptionModel> createDemoCaptions() {
        List<CaptionModel> captions = new ArrayList<>();
        captions.add(new CaptionModel(getString(R.string.demo_caption_1), "00:00", "00:03"));
        captions.add(new CaptionModel(getString(R.string.demo_caption_2), "00:03", "00:07"));
        captions.add(new CaptionModel(getString(R.string.demo_caption_3), "00:07", "00:12"));
        captions.add(new CaptionModel(getString(R.string.demo_caption_4), "00:12", "00:15"));
        return captions;
    }
}
