// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// Import screen: choosing clips from the gallery or filming a new one
public class ImportActivity extends BaseActivity {

    // true when the editor opened this screen, so we return to it and don't open another one
    public static final String EXTRA_FROM_EDITOR = "fromEditor";
    private static final int COLUMNS = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_import);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        setComingSoon(R.id.btnGallery, R.string.import_gallery);
        setComingSoon(R.id.btnCamera, R.string.import_camera);

        // Click "הוסף לפרויקט" -> Editor
        findViewById(R.id.btnAddClips).setOnClickListener(v -> openEditor());

        RecyclerView recyclerView = findViewById(R.id.recyclerClips);
        recyclerView.setLayoutManager(new GridLayoutManager(this, COLUMNS));
        recyclerView.setAdapter(new ClipAdapter(createDemoClips(),
                clip -> showToast(getString(R.string.selected, clip.getName()))));
    }

    private void openEditor() {
        if (!getIntent().getBooleanExtra(EXTRA_FROM_EDITOR, false)) {
            startActivity(new Intent(this, Editor.class));
        }
        finish();
    }

    private List<ClipModel> createDemoClips() {
        String[] durations = {"00:12", "00:45", "00:08", "01:03", "00:27", "00:19"};
        List<ClipModel> clips = new ArrayList<>();
        for (int i = 0; i < durations.length; i++) {
            clips.add(new ClipModel(getString(R.string.demo_clip_name, i + 1), durations[i]));
        }
        return clips;
    }
}
