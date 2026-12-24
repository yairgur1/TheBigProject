// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Parent of all the screens. Holds the code that every screen needs.
public abstract class BaseActivity extends AppCompatActivity {

    // Loads the layout and keeps it away from the system bars and the keyboard
    protected void setupScreen(int layoutId) {
        EdgeToEdge.enable(this);
        setContentView(layoutId);

        View root = findViewById(R.id.main);
        // Save the padding from the XML, so we add to it and don't replace it
        int left = root.getPaddingLeft();
        int top = root.getPaddingTop();
        int right = root.getPaddingRight();
        int bottom = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(left + bars.left, top + bars.top, right + bars.right, bottom + bars.bottom);
            return insets;
        });
    }

    protected void showToast(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    // Toast for a component that has no logic yet
    protected void showComingSoon(@StringRes int nameId) {
        showToast(getString(R.string.coming_soon, getString(nameId)));
    }

    // Connects a component that has no logic yet to its Toast
    protected void setComingSoon(int viewId, @StringRes int nameId) {
        findViewById(viewId).setOnClickListener(v -> showComingSoon(nameId));
    }
}
