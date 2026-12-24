// חלקים בקובץ הזה נוצרו בעזרת AI (Claude)
package com.example.thebigproject;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class ExportActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_export);

        // Click Back button -> Returns to Editor screen
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        setComingSoon(R.id.btnStartExport, R.string.btn_start_export);
        setComingSoon(R.id.btnShareVideo, R.string.btn_share_video);

        setupRadioGroup(R.id.rgQuality);
        setupRadioGroup(R.id.rgFps);
    }

    // Choosing an option shows its name in a Toast
    private void setupRadioGroup(int groupId) {
        RadioGroup group = findViewById(groupId);
        for (int i = 0; i < group.getChildCount(); i++) {
            RadioButton option = (RadioButton) group.getChildAt(i);
            option.setOnClickListener(v -> showToast(getString(R.string.selected, option.getText())));
        }
    }
}
