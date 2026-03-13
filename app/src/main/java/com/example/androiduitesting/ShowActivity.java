package com.example.androiduitesting; // Ensure this matches your package

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        TextView tvCityName = findViewById(R.id.textView_cityName);
        Button btnBack = findViewById(R.id.button_back);

        // Get the city name passed from MainActivity
        String cityName = getIntent().getStringExtra("CITY_NAME");
        if (cityName != null) {
            tvCityName.setText(cityName);
        }

        // Finish this activity to go back to MainActivity
        btnBack.setOnClickListener(v -> finish());
    }
}