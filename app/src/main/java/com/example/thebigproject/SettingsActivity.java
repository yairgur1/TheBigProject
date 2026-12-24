// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Locale;

// Settings screen: user details and app preferences
public class SettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_settings);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.rowEditName).setOnClickListener(v -> showEditNameDialog());
        findViewById(R.id.rowDefaultQuality).setOnClickListener(v -> showQualityDialog());
        findViewById(R.id.rowReminderTime).setOnClickListener(v -> showTimeDialog());
        findViewById(R.id.btnLogout).setOnClickListener(v -> LogoutDialog.show(this));

        setComingSoon(R.id.switchDarkMode, R.string.settings_dark_mode);
        setComingSoon(R.id.switchNotifications, R.string.settings_notifications);
        setComingSoon(R.id.switchVibrate, R.string.settings_vibrate);
        setComingSoon(R.id.switchReminder, R.string.settings_reminder);
    }

    private void showEditNameDialog() {
        View content = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        TextInputLayout input = content.findViewById(R.id.dialogInputLayout);
        input.setHint(R.string.full_name_hint);

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_edit_name)
                .setView(content)
                .setPositiveButton(R.string.save, (dialog, which) -> showComingSoon(R.string.settings_edit_name))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void showQualityDialog() {
        String[] options = {
                getString(R.string.quality_720p),
                getString(R.string.quality_1080p),
                getString(R.string.quality_4k)
        };
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.settings_default_quality)
                .setItems(options, (dialog, which) -> showToast(getString(R.string.selected, options[which])))
                .show();
    }

    // The hour of the daily reminder. The reminder itself will use AlarmManager.
    private void showTimeDialog() {
        TimePickerDialog dialog = new TimePickerDialog(this, (picker, hour, minute) -> {
            String time = String.format(Locale.US, "%02d:%02d", hour, minute);
            showToast(getString(R.string.selected, time));
        }, 20, 0, true);
        dialog.show();
    }
}
