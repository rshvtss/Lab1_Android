package com.example.lab1;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class OutputFragment extends Fragment {
    private TextView resultText;
    private OnCancelListener cancelCallback;

    public interface OnCancelListener {
        void onCancelPressed();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            cancelCallback = (OnCancelListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnCancelListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_output, container, false);
        resultText = v.findViewById(R.id.resultTextView);
        Button btnCancel = v.findViewById(R.id.btnCancel);

        btnCancel.setOnClickListener(view -> cancelCallback.onCancelPressed());

        // Початково ховаємо результат, поки нічого не обрано
        v.setVisibility(View.GONE);
        return v;
    }

    public void displayResult(String text) {
        if (resultText != null && getView() != null) {
            resultText.setText(text);
            getView().setVisibility(View.VISIBLE);
        }
    }

    public void clearResult() {
        if (resultText != null && getView() != null) {
            resultText.setText("");
            getView().setVisibility(View.GONE);
        }
    }
}