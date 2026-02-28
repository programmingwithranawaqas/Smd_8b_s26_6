package com.example.smd_8b_s26_6;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CourseAdapter extends ArrayAdapter<Course> {
    Context context;

    public CourseAdapter(@NonNull Context context, @NonNull List<Course> objects) {
        super(context, 0, objects);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // inflate view

        convertView = LayoutInflater.from(context)
                .inflate(R.layout.single_course_item_design, parent, false);

        // bind data
        TextView tvCC, tvCN, tvCH;
        ImageView ivEdit, ivDel;
        tvCC = convertView.findViewById(R.id.tvCC);
        tvCN = convertView.findViewById(R.id.tvCN);
        tvCH = convertView.findViewById(R.id.tvCH);
        ivEdit = convertView.findViewById(R.id.ivEdit);
        ivDel = convertView.findViewById(R.id.ivDel);
        Course course = getItem(position);

        tvCC.setText(course.getCourceCode());
        tvCN.setText(course.getCourseName());
        tvCH.setText(String.valueOf(course.getCourseCreditHours()));

        ivDel.setOnClickListener((v)->{
            remove(course);
            notifyDataSetChanged();
        });

        ivEdit.setOnClickListener((v)->{
            editCourse(course);
        });

        return convertView;
    }

    private void editCourse(Course course) {
        View view = LayoutInflater.from(context).inflate(R.layout.edit_add_course_dialog_design, null);

        EditText etCC, etCN, etCH;
        Button btnCancel, btnAdd;

        etCC = view.findViewById(R.id.etCC);
        etCN = view.findViewById(R.id.etCN);
        etCH = view.findViewById(R.id.etCH);
        btnCancel = view.findViewById(R.id.btnCancel);
        btnAdd = view.findViewById(R.id.btnAdd);

        etCC.setText(course.getCourceCode());
        etCN.setText(course.getCourseName());
        etCH.setText(String.valueOf(course.getCourseCreditHours()));

        btnAdd.setText("Update");
        AlertDialog updateDialog = new AlertDialog.Builder(context)
                .setTitle("Update Course")
                .setView(view)
                .create();

        btnCancel.setOnClickListener((v)->{
            AlertDialog confirmation = new AlertDialog.Builder(context)
                    .setMessage("Are you sure you want to cancel.")
                    .setPositiveButton("Yes", (a,b)->{
                        updateDialog.dismiss();
                    })
                    .setNegativeButton("No", (a,b)->{})
                    .create();
            confirmation.show();
        });

        btnAdd.setOnClickListener((v)->{
            course.setCourseName(etCN.getText().toString().trim());
            course.setCourceCode(etCC.getText().toString().trim());
            course.setCourseCreditHours(Integer.parseInt(etCH.getText().toString().trim()));

            notifyDataSetChanged();
            Toast.makeText(context, "Edit Course Successfully", Toast.LENGTH_SHORT).show();
            updateDialog.dismiss();
        });



        updateDialog.show();
    }

    @Override
    public int getCount() {
        return super.getCount();
    }
}
