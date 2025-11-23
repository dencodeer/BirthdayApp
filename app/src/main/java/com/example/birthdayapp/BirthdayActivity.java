package com.example.birthdayapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.birthdayapp.databinding.ActivityBirthdayBinding;

public class BirthdayActivity extends AppCompatActivity {

    private ActivityBirthdayBinding binding;
    private TextView tvName, tvAge, tvCongrats;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBirthdayBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initializeViews();
        displayBirthdayData();
        setupBackButton();
    }

    private void initializeViews() {
        tvName = binding.tvName;
        tvAge = binding.tvAge;
        tvCongrats = binding.tvCongrats;
        btnBack = binding.btnBack;
    }

    private void displayBirthdayData() {
        String name = getIntent().getStringExtra("NAME");
        int age = getIntent().getIntExtra("AGE", 0);

        tvName.setText(name);
        tvAge.setText(formatAgeText(age));

        setCongratsText(age);
    }

    private String formatAgeText(int age) {
        String ageTemplate;

        if (age % 10 == 1 && age % 100 != 11) {
            ageTemplate = getString(R.string.age_template_single);
        } else if ((age % 10 >= 2 && age % 10 <= 4) && (age % 100 < 10 || age % 100 >= 20)) {
            ageTemplate = getString(R.string.age_template_few);
        } else {
            ageTemplate = getString(R.string.age_template_many);
        }

        return String.format(ageTemplate, age);
    }

    private void setCongratsText(int age) {
        if (age < 18) {
            tvCongrats.setText(R.string.happy_birthday);
        } else if (age < 30) {
            tvCongrats.setText(R.string.congratulations);
        } else {
            tvCongrats.setText(R.string.anniversary);
        }
    }

    private void setupBackButton() {
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}