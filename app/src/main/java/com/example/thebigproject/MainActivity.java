// חלקים בקובץ הזה נוצרו בעזרת AI (Claude)
package com.example.thebigproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupMenu;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

// Main screen: the list of projects, and the way to all the other screens
public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupScreen(R.layout.activity_main);

        findViewById(R.id.btnMenu).setOnClickListener(this::showMenu);

        // Click "פרויקט חדש" -> Asks for a name and opens the import screen
        findViewById(R.id.cardNewProject).setOnClickListener(v -> showNewProjectDialog());

        // Click a format -> Opens Editor
        findViewById(R.id.cardRatio169).setOnClickListener(v -> openEditor());
        findViewById(R.id.cardRatio916).setOnClickListener(v -> openEditor());
        findViewById(R.id.cardRatio11).setOnClickListener(v -> openEditor());

        // Click any Previous Project in RecyclerView -> Opens Editor
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProjectAdapter(createDemoProjects(), project -> openEditor()));
    }

    private List<ProjectModel> createDemoProjects() {
        List<ProjectModel> projects = new ArrayList<>();
        projects.add(new ProjectModel(getString(R.string.demo_project_1), getString(R.string.demo_project_1_date)));
        projects.add(new ProjectModel(getString(R.string.demo_project_2), getString(R.string.demo_project_2_date)));
        projects.add(new ProjectModel(getString(R.string.demo_project_3), getString(R.string.demo_project_3_date)));
        return projects;
    }

    // Opens the menu with settings and logout
    private void showMenu(View anchor) {
        PopupMenu menu = new PopupMenu(this, anchor);
        menu.inflate(R.menu.menu_main);
        menu.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.menuSettings) {
                startActivity(new Intent(this, SettingsActivity.class));
            } else if (item.getItemId() == R.id.menuLogout) {
                LogoutDialog.show(this);
            }
            return true;
        });
        menu.show();
    }

    private void showNewProjectDialog() {
        View content = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        TextInputLayout input = content.findViewById(R.id.dialogInputLayout);
        input.setHint(R.string.project_name_hint);

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.new_project)
                .setView(content)
                .setPositiveButton(R.string.create, (dialog, which) ->
                        startActivity(new Intent(this, ImportActivity.class)))
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void openEditor() {
        startActivity(new Intent(this, Editor.class));
    }
}
