// חלקים בקובץ הזה נוצרו בעזרת AI (Claude)
package com.example.thebigproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputLayout;

// Login and sign up screen. The same screen switches between the two modes.
public class LoginActivity extends BaseActivity {

    private boolean isRegisterMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_login);

        // Click "כניסה" / "הרשמה" -> Opens the main screen
        findViewById(R.id.Enter).setOnClickListener(v -> openMain());

        // Click "אין לך חשבון?" -> Switches between login and sign up
        findViewById(R.id.tvSwitchMode).setOnClickListener(v -> {
            isRegisterMode = !isRegisterMode;
            updateMode();
        });

        findViewById(R.id.tvForgotPassword).setOnClickListener(v -> showResetPasswordDialog());
        setComingSoon(R.id.cbRememberMe, R.string.remember_me);

        // Keep the mode when the phone is rotated
        if (savedInstanceState != null) {
            isRegisterMode = savedInstanceState.getBoolean("isRegisterMode");
        }
        updateMode();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("isRegisterMode", isRegisterMode);
    }

    // Shows the fields and texts that match the current mode
    private void updateMode() {
        int registerOnly = isRegisterMode ? View.VISIBLE : View.GONE;
        int loginOnly = isRegisterMode ? View.GONE : View.VISIBLE;

        findViewById(R.id.inputLayoutFullName).setVisibility(registerOnly);
        findViewById(R.id.inputLayoutConfirmPassword).setVisibility(registerOnly);
        findViewById(R.id.tvForgotPassword).setVisibility(loginOnly);

        TextView subtitle = findViewById(R.id.tvSubtitle);
        Button enter = findViewById(R.id.Enter);
        TextView switchMode = findViewById(R.id.tvSwitchMode);
        subtitle.setText(isRegisterMode ? R.string.register_subtitle : R.string.login_subtitle);
        enter.setText(isRegisterMode ? R.string.register_button : R.string.login_button);
        switchMode.setText(isRegisterMode ? R.string.switch_to_login : R.string.switch_to_register);
    }

    private void showResetPasswordDialog() {
        View content = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        TextInputLayout input = content.findViewById(R.id.dialogInputLayout);
        input.setHint(R.string.email_hint);

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.reset_password_title)
                .setView(content)
                .setPositiveButton(R.string.send, (dialog, which) -> showComingSoon(R.string.reset_password_title))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void openMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish(); // So the back button doesn't return to the login screen
    }
}
