package com.example.myapplication5;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentSecond extends Fragment {

    public FragmentSecond() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_seconed, container, false);

        EditText editUsername = view.findViewById(R.id.Username);
        EditText editPassword = view.findViewById(R.id.Password);
        Button buttonLogin = view.findViewById(R.id.Login);
        Button buttonCancel = view.findViewById(R.id.Cancel);

        // LOGIN BUTTON
        buttonLogin.setOnClickListener(v -> {
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                Toast.makeText(getActivity(), "Please fill both fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getActivity(), "Login successful for: " + username, Toast.LENGTH_SHORT).show();

                // Save to SharedPreferences (optional)
                if (getActivity() != null) {
                    getActivity()
                            .getSharedPreferences("table", Context.MODE_PRIVATE)
                            .edit()
                            .putString("username", username)
                            .apply();
                }
            }
        });

        // CANCEL BUTTON
        buttonCancel.setOnClickListener(v -> {
            editUsername.setText("");
            editPassword.setText("");
            Toast.makeText(getActivity(), "Fields cleared", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
