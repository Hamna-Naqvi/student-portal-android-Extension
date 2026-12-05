
package com.example.studentportal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import android.view.ContextMenu;
import androidx.fragment.app.Fragment;




public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {
    Context context;
    ArrayList<Student> studentList;
    Fragment fragment;
    public StudentAdapter(Context context,
                          ArrayList<Student> studentList,
                          Fragment fragment) {

        this.context = context;
        this.studentList = studentList;
        this.fragment = fragment;
    }
    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        holder.txtName.setText(student.name);
        holder.txtRollNumber.setText("Roll Number: " + student.rollNumber);
        holder.txtDepartment.setText("Department: " + student.department);
        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, v);
            popup.getMenu().add("View Details");
            popup.getMenu().add("Edit Student");
            popup.getMenu().add("Delete Student");

            popup.setOnMenuItemClickListener(item -> {

                String selected = item.getTitle().toString();

                Toast.makeText(context, selected,
                        Toast.LENGTH_SHORT).show();

                return true;
            });

            popup.show();
        });

        holder.itemView.setTag(position);

        fragment.registerForContextMenu(holder.itemView);
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtRollNumber, txtDepartment;
        Button btnMore;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtRollNumber = itemView.findViewById(R.id.txtRollNumber);
            txtDepartment = itemView.findViewById(R.id.txtDepartment);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}

