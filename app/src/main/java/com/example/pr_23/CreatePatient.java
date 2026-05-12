package com.example.pr_23;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class CreatePatient extends AppCompatActivity {

    private Spinner spinnerGender; // Оставляем id spinnerGender для совместимости с XML

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_patient);

        // Находим Spinner
        spinnerGender = findViewById(R.id.spinnerGender);

        // Создаём список из 5 "видов полов"
        List<String> floorTypes = new ArrayList<>();
        floorTypes.add("Паркетный");
        floorTypes.add("Ламинатный");
        floorTypes.add("Линолеумный");
        floorTypes.add("Ковролиновый");
        floorTypes.add("Плиточный");

        // Настраиваем адаптер для Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, floorTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(adapter);

        // Обработка системных отступов (ваша часть)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}