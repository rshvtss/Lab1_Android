package com.example.lab1;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ListView listView = findViewById(R.id.historyListView);
        TextView emptyText = findViewById(R.id.emptyTextView);
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        Button btnBack = findViewById(R.id.btnBack);

        // Отримуємо дані з бази
        List<String> data = dbHelper.getAllData();

        // Логіка кнопки "Назад"
        btnBack.setOnClickListener(v -> {
            // Закриває поточну активність і повертає до попередньої (MainActivity)
            finish();
        });

        // Перевірка на наявність даних
        if (data.isEmpty()) {
            emptyText.setText("Storage is empty – no data found.");
        } else {
            emptyText.setText(""); // Очищаємо текст, якщо дані є
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);
            listView.setAdapter(adapter);
        }

    }
}