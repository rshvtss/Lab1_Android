package com.example.lab1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

// Головна активність, що керує фрагментами
public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener, OutputFragment.OnCancelListener {

    private InputFragment inputFrag;
    private OutputFragment outputFrag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ініціалізуємо фрагменти
        inputFrag = new InputFragment();
        outputFrag = new OutputFragment();

        // Додаємо їх у відповідні контейнери (FrameLayout в activity_main.xml)
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container_input, inputFrag)
                .replace(R.id.container_output, outputFrag)
                .commit();
    }

    // Отримання даних з InputFragment
    @Override
    public void onDataSent(String data) {
        if (outputFrag != null) {
            outputFrag.displayResult("Обрано: " + data);
        }
    }

    // Реакція на кнопку Cancel в OutputFragment
    @Override
    public void onCancelPressed() {
        if (outputFrag != null) {
            outputFrag.clearResult(); // Приховати/очистити результат
        }
        if (inputFrag != null) {
            inputFrag.resetInput();   // Скинути Spinner у першому фрагменті
        }
    }
}