// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.app.Activity;
import android.content.Intent;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

// The "are you sure?" dialog of logout. Used by the main screen and by the settings screen.
public class LogoutDialog {

    public static void show(Activity activity) {
        new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.logout)
                .setMessage(R.string.logout_question)
                .setPositiveButton(R.string.logout, (dialog, which) -> logout(activity))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private static void logout(Activity activity) {
        Intent intent = new Intent(activity, LoginActivity.class);
        // Closes all the open screens, so the back button can't return to them
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        activity.startActivity(intent);
    }
}
