package com.example.lab1;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {
    private Spinner spinner;
    private OnInputListener callback;

    public interface OnInputListener {
        void onDataSent(String data);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            callback = (OnInputListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnInputListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_input, container, false);
        spinner = v.findViewById(R.id.languageSpinner);
        Button btnOk = v.findViewById(R.id.btnOk);

        String[] languages = {"Select language...", "Java", "Kotlin", "Python", "C++", "JavaScript"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, languages);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnOk.setOnClickListener(view -> {
            if (spinner.getSelectedItemPosition() == 0) {
                Toast.makeText(getContext(), "Please select a language!", Toast.LENGTH_SHORT).show();
            } else {
                callback.onDataSent(spinner.getSelectedItem().toString());
            }
        });
        return v;
    }

    public void resetInput() {
        if (spinner != null) spinner.setSelection(0);
    }
}