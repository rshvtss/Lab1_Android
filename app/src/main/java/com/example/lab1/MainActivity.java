package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Spinner spinner = findViewById(R.id.languageSpinner);
        Button btnOk = findViewById(R.id.btnOk);
        Button btnCancel = findViewById(R.id.btnCancel);
        TextView resultText = findViewById(R.id.resultTextView);

        // Додаємо "Select language..." як перший елемент для перевірки вибору
        String[] languages = {"Select language...", "Java", "Kotlin", "Python", "C++", "JavaScript"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                languages
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Перевірка: чи обрано щось крім першого пункту-підказки
                if (spinner.getSelectedItemPosition() == 0) {
                    // Виведення спливаючого вікна (Toast)
                    Toast.makeText(MainActivity.this,
                            "Please complete all inputs – select a language!",
                            Toast.LENGTH_SHORT).show();

                    // Також можна вивести в консоль (латиницею)
                    System.out.println("Error: No language selected.");
                } else {
                    String selectedLanguage = spinner.getSelectedItem().toString();
                    resultText.setText(selectedLanguage);
                    System.out.println("Selected: " + selectedLanguage);
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resultText.setText("");
                spinner.setSelection(0); // Скидання списку на початковий стан
            }
        });
    }
}