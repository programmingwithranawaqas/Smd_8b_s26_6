package com.example.smd_8b_s26_6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    CourseAdapter adapter;
    ArrayList<Course> courses;
    ListView lvCourses;
    FloatingActionButton btnAddNewCourse;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        courses = new ArrayList<>();
        lvCourses = findViewById(R.id.lvCourses);
        btnAddNewCourse = findViewById(R.id.btnAddNewCourse);
        adapter = new CourseAdapter(this, courses);
        lvCourses.setAdapter(adapter);

        btnAddNewCourse.setOnClickListener((v)->{
            addNewCourse();
        });

    }

    private void addNewCourse() {
        View view = LayoutInflater.from(this)
                .inflate(R.layout.edit_add_course_dialog_design, null);
        EditText etCC, etCN, etCH;
        Button btnCancel, btnAdd;

        etCC = view.findViewById(R.id.etCC);
        etCN = view.findViewById(R.id.etCN);
        etCH = view.findViewById(R.id.etCH);
        btnCancel = view.findViewById(R.id.btnCancel);
        btnAdd = view.findViewById(R.id.btnAdd);

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this)
                        .setTitle("Adding New Course")
                        .setView(view);
        AlertDialog addCourseDialog = builder.create();
        addCourseDialog.show();

        btnAdd.setOnClickListener((v)->{
            String name = etCN.getText().toString().trim();
            String code = etCC.getText().toString().trim();
            int credits = Integer.parseInt(etCH.getText().toString().trim());
            courses.add(new Course(code, name, credits));
            Toast.makeText(this, "Course Added...", Toast.LENGTH_SHORT).show();
            adapter.notifyDataSetChanged();
            addCourseDialog.dismiss();
        });
        btnCancel.setOnClickListener((v)->{
            AlertDialog.Builder confirmation = new AlertDialog.Builder(this).setMessage("Do you want to close it?")
                    .setPositiveButton("Yes", (a, b)->{
                        addCourseDialog.dismiss();
                    })
                    .setNegativeButton("No", (a, b)->{});
            confirmation.create().show();
        });

    }
}