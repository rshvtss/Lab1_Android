package com.example.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener, OutputFragment.OnCancelListener {

    private InputFragment inputFrag;
    private OutputFragment outputFrag;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        inputFrag = new InputFragment();
        outputFrag = new OutputFragment();

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container_input, inputFrag)
                .replace(R.id.container_output, outputFrag)
                .commit();

        // Кнопка "Відкрити" для переходу до історії
        Button btnOpen = findViewById(R.id.btnOpenHistory);
        btnOpen.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onDataSent(String data) {
        // 1. Відображення у фрагменті
        outputFrag.displayResult("Chosen: " + data);

        // 2. Запис у базу даних
        boolean isInserted = dbHelper.addData(data);
        if (isInserted) {
            Toast.makeText(this, "Data saved successfully!", Toast.LENGTH_SHORT).show();
            System.out.println("Database: Record added – " + data);
        } else {
            Toast.makeText(this, "Failed to save data.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onCancelPressed() {
        outputFrag.clearResult();
        inputFrag.resetInput();
    }
}