
package com.example.studentportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        MaterialCardView courses =
                view.findViewById(R.id.cardCourses);

        MaterialCardView assignments =
                view.findViewById(R.id.cardAssignments);

        MaterialCardView results =
                view.findViewById(R.id.cardResults);

        MaterialCardView announcements =
                view.findViewById(R.id.cardAnnouncements);

        courses.setOnClickListener(v ->
                showMessage("Courses selected"));

        assignments.setOnClickListener(v ->
                showMessage("Assignments selected"));

        results.setOnClickListener(v ->
                showMessage("Results selected"));

        announcements.setOnClickListener(v ->
                showMessage("Announcements selected"));

        return view;
    }

    private void showMessage(String message) {

        Toast.makeText(
                requireContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }
}
