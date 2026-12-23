package com.example.thebigproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_select_project);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Click "פרויקט חדש" -> Opens Editor
        View cardNewProject = findViewById(R.id.cardNewProject);
        if (cardNewProject != null) {
            cardNewProject.setOnClickListener(v -> openEditor());
        }

        // Click Format 16:9 -> Opens Editor
        View cardRatio169 = findViewById(R.id.cardRatio169);
        if (cardRatio169 != null) {
            cardRatio169.setOnClickListener(v -> openEditor());
        }

        // Click Format 9:16 -> Opens Editor
        View cardRatio916 = findViewById(R.id.cardRatio916);
        if (cardRatio916 != null) {
            cardRatio916.setOnClickListener(v -> openEditor());
        }

        // Click Format 1:1 -> Opens Editor
        View cardRatio11 = findViewById(R.id.cardRatio11);
        if (cardRatio11 != null) {
            cardRatio11.setOnClickListener(v -> openEditor());
        }

        // Click any Previous Project in RecyclerView -> Opens Editor
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));

            List<ProjectModel> projects = new ArrayList<>();
            projects.add(new ProjectModel(getString(R.string.demo_project_1), getString(R.string.demo_project_1_date)));
            projects.add(new ProjectModel(getString(R.string.demo_project_2), getString(R.string.demo_project_2_date)));
            projects.add(new ProjectModel(getString(R.string.demo_project_3), getString(R.string.demo_project_3_date)));

            ProjectAdapter adapter = new ProjectAdapter(projects, project -> openEditor());
            recyclerView.setAdapter(adapter);
        }
    }

    private void openEditor() {
        Intent intent = new Intent(Home.this, Editor.class);
        startActivity(intent);
    }
}