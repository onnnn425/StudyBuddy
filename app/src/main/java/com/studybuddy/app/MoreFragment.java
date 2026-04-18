package com.studybuddy.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MoreFragment extends Fragment {

    public MoreFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_more, container, false);

        Button buttonPomodoro = view.findViewById(R.id.buttonPomodoro);
        Button buttonCalendar = view.findViewById(R.id.buttonCalendar);
        Button buttonProfile = view.findViewById(R.id.buttonProfile);

        buttonPomodoro.setOnClickListener(v -> openFragment(new PomodoroFragment()));
        buttonCalendar.setOnClickListener(v -> openFragment(new CalendarFragment()));
        buttonProfile.setOnClickListener(v -> openFragment(new ProfileFragment()));

        return view;
    }

    private void openFragment(Fragment fragment) {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
