package com.studybuddy.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PomodoroFragment extends Fragment {

    public PomodoroFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pomodoro, container, false);

        Button buttonStartPomodoro = view.findViewById(R.id.buttonStartPomodoro);
        buttonStartPomodoro.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Pomodoro timer coming soon", Toast.LENGTH_SHORT).show()
        );

        return view;
    }
}
