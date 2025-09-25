package com.example.myapplication5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentFirst extends Fragment {

    public FragmentFirst() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_first, container, false);

        Button buttonExit = view.findViewById(R.id.Exit);



        // EXIT BUTTON
        buttonExit.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().finishAffinity(); // Close the app completely
                System.exit(0);
            }
        });

        return view;
    }
}
