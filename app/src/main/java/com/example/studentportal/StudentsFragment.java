
package com.example.studentportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;

import java.util.ArrayList;

public class StudentsFragment extends Fragment {

    RecyclerView recyclerStudents;
    StudentAdapter studentAdapter;
    ArrayList<Student> studentList;

    int selectedPosition = -1;
    public StudentsFragment() {
        // Required empty constructor
    }
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_student,
                container,
                false
        );
        recyclerStudents = view.findViewById(R.id.recyclerStudents);
        recyclerStudents.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );
        studentList = new ArrayList<>();
        studentList.add(new Student(
                "Ali Ahmed",
                "101",
                "Computer Science"
        ));
        studentList.add(new Student(
                "Ahmed Khan",
                "102",
                "Software Engineering"
        ));
        studentList.add(new Student(
                "Hamza Ali",
                "103",
                "Information Technology"
        ));

        studentList.add(new Student(
                "Usman Tariq",
                "104",
                "Computer Science"
        ));

        studentList.add(new Student(
                "Hassan Raza",
                "105",
                "Software Engineering"
        ));

        studentAdapter = new StudentAdapter(
                requireContext(),
                studentList,
                this
        );

        recyclerStudents.setAdapter(studentAdapter);

        return view;
    }
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        selectedPosition = recyclerStudents.getChildAdapterPosition(v);
        if (selectedPosition == RecyclerView.NO_POSITION) {
            return;}
        menu.setHeaderTitle("Student Options");
        menu.add(Menu.NONE, 1, Menu.NONE, "Edit Student");
        menu.add(Menu.NONE, 2, Menu.NONE, "Delete Student");}
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (selectedPosition < 0 ||
                selectedPosition >= studentList.size()) {
            return super.onContextItemSelected(item);}
        if (item.getItemId() == 1) {
            Student student = studentList.get(selectedPosition);
            android.widget.Toast.makeText(
                    requireContext(),
                    "Edit: " + student.name,
                    android.widget.Toast.LENGTH_SHORT
            ).show();
            return true;}
        else if (item.getItemId() == 2) {
            studentList.remove(selectedPosition);
            studentAdapter.notifyDataSetChanged();
            android.widget.Toast.makeText(
                    requireContext(),
                    "Student Deleted",
                    android.widget.Toast.LENGTH_SHORT
            ).show();
            return true;}
        return super.onContextItemSelected(item);
    }
}
