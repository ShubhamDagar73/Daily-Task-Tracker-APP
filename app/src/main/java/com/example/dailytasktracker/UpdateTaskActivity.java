package com.example.dailytasktracker;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class UpdateTaskActivity extends AppCompatActivity {

    EditText etUpdateTaskName, etUpdateDescription;
    Button btnUpdate;

    TaskDbHelper dbHelper;
    int taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_task);

        etUpdateTaskName = findViewById(R.id.etUpdateTaskName);
        etUpdateDescription = findViewById(R.id.etUpdateDescription);
        btnUpdate = findViewById(R.id.btnUpdateTask);
        dbHelper = new TaskDbHelper(this);

        taskId = getIntent().getIntExtra("id", -1);
        String taskName = getIntent().getStringExtra("taskName");
        String description = getIntent().getStringExtra("description");

        etUpdateTaskName.setText(taskName);
        etUpdateDescription.setText(description);

        btnUpdate.setOnClickListener(v -> {
            String newTaskName = etUpdateTaskName.getText().toString().trim();
            String newDescription = etUpdateDescription.getText().toString().trim();
            if (!newTaskName.isEmpty() && !newDescription.isEmpty()) {
                dbHelper.updateTask(taskId, newTaskName, newDescription);
                finish();
            }
        });
    }
}


