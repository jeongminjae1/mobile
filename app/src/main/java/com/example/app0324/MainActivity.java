package com.example.app0324;

import android.os.Bundle;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TimePicker timePicker = findViewById(R.id.timePicker);
        TextView textView = findViewById(R.id.textView);
        timePicker.setOnTimeChangedListener((view, hourOfDay, minute) -> {
            String time = String.format("%02d:%02d", hourOfDay, minute);
            textView.setText("선택한 날짜와 시간 : " + time);

        });
        DatePicker datePicker = findViewById(R.id.datePicker);
        datePicker.init(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth(), (view, year, monthOfYear, dayOfMonth) -> {
            String date = String.format("%04d-%02d-%02d", year, monthOfYear + 1, dayOfMonth);
            textView.setText(textView.getText().toString() + "선택한 날짜와 시간 : " + date);

        });


    }
}